public class DiagnosisResult {
    private String diseaseName;
    private double probability;
    private String cure;

    public DiagnosisResult(String diseaseName, double probability, String cure) {
        this.diseaseName = diseaseName;
        this.probability = probability;
        this.cure = cure;
    }

    public String getDiseaseName() { return diseaseName; }
    public double getProbability() { return probability; }
    public String getCure() { return cure; }
}