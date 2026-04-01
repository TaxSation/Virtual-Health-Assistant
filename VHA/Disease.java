public class Disease {
    private String name;
    private String cure;
    private Symptom[] symptoms;
    private int symptomCount;

    public Disease(String name, String cure) {
        this.name = name;
        this.cure = cure;
        this.symptoms = new Symptom[20]; // Changed from ArrayList
        this.symptomCount = 0;
    }

    public void addSymptom(String symptomName, int weight) {
        if (symptomCount < symptoms.length) {
            symptoms[symptomCount] = new Symptom(symptomName.toLowerCase(), weight);
            symptomCount++;
        }
    }

    public String getName() { return name; }
    public String getCure() { return cure; }
    public Symptom[] getSymptoms() { return symptoms; }
    public int getSymptomCount() { return symptomCount; }
}