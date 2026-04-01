import java.util.*;

public class DiagnosisEngine {

    private Disease[] diseases;

    public DiagnosisEngine() {
        diseases = new Disease[15];

        Disease flu = new Disease("Flu", "Rest, stay hydrated, and use over-the-counter pain relievers. Antiviral drugs may be prescribed.");
        flu.addSymptom("fever", 5); flu.addSymptom("cough", 4); flu.addSymptom("fatigue", 3);
        flu.addSymptom("body ache", 4); flu.addSymptom("chills", 3); flu.addSymptom("sore throat", 3);

        Disease covid = new Disease("COVID-19", "Isolate, rest, stay hydrated. Monitor oxygen levels. Antivirals like Paxlovid for high-risk patients.");
        covid.addSymptom("fever", 5); covid.addSymptom("cough", 4); covid.addSymptom("loss of taste", 5);
        covid.addSymptom("loss of smell", 5); covid.addSymptom("breathing difficulty", 5); covid.addSymptom("fatigue", 3);

        Disease dengue = new Disease("Dengue", "Strict fluid replacement, rest, and pain relievers like acetaminophen (avoid ibuprofen).");
        dengue.addSymptom("fever", 5); dengue.addSymptom("headache", 4); dengue.addSymptom("joint pain", 5);
        dengue.addSymptom("rash", 4); dengue.addSymptom("muscle pain", 4); dengue.addSymptom("eye pain", 3);

        Disease malaria = new Disease("Malaria", "Prescription antimalarial medications such as Artemisinin-based combination therapies (ACTs).");
        malaria.addSymptom("fever", 5); malaria.addSymptom("chills", 5); malaria.addSymptom("sweating", 4);
        malaria.addSymptom("nausea", 3); malaria.addSymptom("headache", 3);

        Disease pneumonia = new Disease("Pneumonia", "Antibiotics (if bacterial), rest, and oxygen therapy if breathing is severely impaired.");
        pneumonia.addSymptom("fever", 5); pneumonia.addSymptom("cough", 4); pneumonia.addSymptom("breathing difficulty", 5);
        pneumonia.addSymptom("chest pain", 4); pneumonia.addSymptom("phlegm", 4);

        Disease cold = new Disease("Common Cold", "Rest, plenty of fluids, and over-the-counter decongestants.");
        cold.addSymptom("runny nose", 5); cold.addSymptom("sore throat", 4); cold.addSymptom("sneezing", 4);
        cold.addSymptom("cough", 3); cold.addSymptom("mild headache", 2);

        Disease typhoid = new Disease("Typhoid", "Prescription antibiotics (like ciprofloxacin) and plenty of fluids.");
        typhoid.addSymptom("high fever", 5); typhoid.addSymptom("weakness", 4); typhoid.addSymptom("stomach pain", 4);
        typhoid.addSymptom("constipation", 3); typhoid.addSymptom("rash", 2);

        Disease foodPoisoning = new Disease("Food Poisoning", "Stay hydrated with electrolytes, eat a bland diet, and rest.");
        foodPoisoning.addSymptom("nausea", 5); foodPoisoning.addSymptom("vomiting", 5); foodPoisoning.addSymptom("diarrhea", 5);
        foodPoisoning.addSymptom("stomach cramps", 4); foodPoisoning.addSymptom("fever", 2);

        Disease migraine = new Disease("Migraine", "Rest in a dark, quiet room. Take pain relievers or prescribed triptans.");
        migraine.addSymptom("severe headache", 5); migraine.addSymptom("nausea", 4); migraine.addSymptom("sensitivity to light", 5);
        migraine.addSymptom("sensitivity to sound", 4); migraine.addSymptom("vision changes", 3);

        Disease asthma = new Disease("Asthma", "Use a quick-relief albuterol inhaler. Avoid triggers.");
        asthma.addSymptom("wheezing", 5); asthma.addSymptom("breathing difficulty", 5); asthma.addSymptom("chest tightness", 4);
        asthma.addSymptom("coughing", 3);

        Disease bronchitis = new Disease("Bronchitis", "Rest, drink fluids, use a humidifier, and take cough suppressants.");
        bronchitis.addSymptom("cough", 5); bronchitis.addSymptom("phlegm", 5); bronchitis.addSymptom("fatigue", 3);
        bronchitis.addSymptom("shortness of breath", 4); bronchitis.addSymptom("chest discomfort", 3);

        Disease appendicitis = new Disease("Appendicitis", "Requires immediate medical attention, often involving surgical removal (appendectomy).");
        appendicitis.addSymptom("sudden right-side abdominal pain", 5); appendicitis.addSymptom("nausea", 4); 
        appendicitis.addSymptom("vomiting", 4); appendicitis.addSymptom("loss of appetite", 3); appendicitis.addSymptom("fever", 3);

        Disease measles = new Disease("Measles", "Supportive care, Vitamin A supplements, and fever reducers.");
        measles.addSymptom("high fever", 5); measles.addSymptom("cough", 4); measles.addSymptom("runny nose", 4);
        measles.addSymptom("body rash", 5); measles.addSymptom("red eyes", 3);

        Disease chickenpox = new Disease("Chickenpox", "Calamine lotion, antihistamines to relieve itching, and antiviral drugs for severe cases.");
        chickenpox.addSymptom("itchy blisters", 5); chickenpox.addSymptom("fever", 4); chickenpox.addSymptom("fatigue", 3);
        chickenpox.addSymptom("loss of appetite", 3);

        Disease gastroenteritis = new Disease("Gastroenteritis (Stomach Flu)", "Oral rehydration solutions, rest, and gradually introducing bland foods.");
        gastroenteritis.addSymptom("watery diarrhea", 5); gastroenteritis.addSymptom("abdominal cramps", 4);
        gastroenteritis.addSymptom("nausea", 4); gastroenteritis.addSymptom("vomiting", 4); gastroenteritis.addSymptom("low-grade fever", 3);

        diseases[0] = flu;
        diseases[1] = covid;
        diseases[2] = dengue;
        diseases[3] = malaria;
        diseases[4] = pneumonia;
        diseases[5] = cold;
        diseases[6] = typhoid;
        diseases[7] = foodPoisoning;
        diseases[8] = migraine;
        diseases[9] = asthma;
        diseases[10] = bronchitis;
        diseases[11] = appendicitis;
        diseases[12] = measles;
        diseases[13] = chickenpox;
        diseases[14] = gastroenteritis;
    }

    public String[] getAllSymptoms() {
        Set<String> uniqueSymptoms = new HashSet<>();
        
        for (Disease d : diseases) {
            for (int i = 0; i < d.getSymptomCount(); i++) {
                uniqueSymptoms.add(d.getSymptoms()[i].name);
            }
        }
        
        String[] result = uniqueSymptoms.toArray(new String[0]);
        Arrays.sort(result); 
        return result;
    }

    public DiagnosisResult[] diagnose(String[] patientSymptoms){
        List<DiagnosisResult> results = new ArrayList<>();
        Set<String> patientSympSet = new HashSet<>(Arrays.asList(patientSymptoms));

        for (Disease d : diseases) {
            int totalWeight = 0;
            int matchedWeight = 0;

            for (int i = 0; i < d.getSymptomCount(); i++) {
                Symptom s = d.getSymptoms()[i];
                totalWeight += s.weight;
                
                if (patientSympSet.contains(s.name)) {
                    matchedWeight += s.weight;
                }
            }

            double probability = totalWeight == 0 ? 0 : ((double)matchedWeight / totalWeight) * 100;

            if (probability > 0) {
                results.add(new DiagnosisResult(d.getName(), probability, d.getCure()));
            }
        }

        results.sort((a, b) -> Double.compare(b.getProbability(), a.getProbability()));
        
        int topCount = Math.min(5, results.size());
        DiagnosisResult[] topResults = new DiagnosisResult[topCount];
        for(int i = 0; i < topCount; i++) {
            topResults[i] = results.get(i);
        }
        
        return topResults;
    }
}