import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.util.*;
import java.util.stream.Collectors;

public class WebServer {

    static DiagnosisEngine engine = new DiagnosisEngine();
    static Patient[] patientDatabase = new Patient[1000];
    static int patientCount = 0;

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        server.createContext("/", (HttpExchange exchange) -> {
            String path = exchange.getRequestURI().getPath();
            if(path.equals("/")) {
                path = "/index.html";
            }
            File file = new File("." + path);

            if(!file.exists()){
                String response = "404 Not Found";
                exchange.sendResponseHeaders(404, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
                return;
            }

            String contentType = getContentType(path);
            byte[] bytes = Files.readAllBytes(file.toPath());

            exchange.getResponseHeaders().set("Content-Type", contentType);
            exchange.sendResponseHeaders(200, bytes.length);

            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        });

        server.createContext("/symptoms", (HttpExchange exchange) -> {
            if(exchange.getRequestMethod().equalsIgnoreCase("GET")){
                String[] symptoms = engine.getAllSymptoms();
                String jsonParts = Arrays.stream(symptoms)
                                         .map(s -> "\"" + s + "\"")
                                         .collect(Collectors.joining(","));
                
                byte[] respBytes = ("[" + jsonParts + "]").getBytes();
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, respBytes.length);

                OutputStream os = exchange.getResponseBody();
                os.write(respBytes);
                os.close();
            }
        });

        server.createContext("/diagnose", (HttpExchange exchange) -> {
            if(exchange.getRequestMethod().equalsIgnoreCase("POST")){

                BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody()));
                String body = reader.readLine(); 

                String[] parts = body.split("\\|");
                String id = parts[0];
                int age = Integer.parseInt(parts[1]);
                String gender = parts[2];
                
                String[] symptoms = new String[0];
                if (parts.length > 3 && !parts[3].isEmpty()) {
                    symptoms = parts[3].split(",");
                }

                DiagnosisResult[] result = engine.diagnose(symptoms);

                if (result.length > 0) {
                    DiagnosisResult topResult = result[0];
                    if (patientCount < patientDatabase.length) {
                        patientDatabase[patientCount++] = new Patient(id, age, gender, topResult.getDiseaseName(), topResult.getCure());
                    }
                }

                String jsonParts = Arrays.stream(result)
                                         .map(dr -> String.format(Locale.US,
                                             "{\"diseaseName\": \"%s\",\"probability\": %.1f,\"cure\": \"%s\"}",
                                             dr.getDiseaseName(), dr.getProbability(), dr.getCure()))
                                         .collect(Collectors.joining(","));

                byte[] respBytes = ("[" + jsonParts + "]").getBytes();
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, respBytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(respBytes);
                os.close();
            }
        });

        server.createContext("/api/patients", (HttpExchange exchange) -> {
            if(exchange.getRequestMethod().equalsIgnoreCase("GET")){
                String jsonParts = Arrays.stream(patientDatabase, 0, patientCount)
                                         .map(p -> String.format(
                                             "{\"id\":\"%s\",\"age\":%d,\"gender\":\"%s\",\"disease\":\"%s\",\"cure\":\"%s\"}",
                                             p.getId(), p.getAge(), p.getGender(), p.getTopDisease(), p.getTopCure().replace("\"", "\\\"")))
                                         .collect(Collectors.joining(","));

                byte[] respBytes = ("[" + jsonParts + "]").getBytes();
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, respBytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(respBytes);
                os.close();
            }
        });

        server.start();
        System.out.println("Server running at http://localhost:8000");
    }

    static String getContentType(String path){
        if(path.endsWith(".html")) return "text/html";
        if(path.endsWith(".css")) return "text/css";
        if(path.endsWith(".js")) return "application/javascript";
        return "text/plain";
    }
}