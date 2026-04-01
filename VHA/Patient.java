public class Patient {
    private String id;
    private int age;
    private String gender;
    private String topDisease;
    private String topCure;

    public Patient(String id, int age, String gender, String topDisease, String topCure) {
        this.id = id;
        this.age = age;
        this.gender = gender;
        this.topDisease = topDisease;
        this.topCure = topCure;
    }

    public String getId() { return id; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getTopDisease() { return topDisease; }
    public String getTopCure() { return topCure; }
}