package Patient;

public class patient {
    private int patientId;
    private String name;
    private String disease;
    private int age;
    public patient(int patientId, String name, String disease, int age){
        this.patientId=patientId;
        this.name=name;
        this.disease=disease;
        this.age=age;
    }
    public int getPatientId(){
        return patientId;
    }
    public String getName(){
        return name;
    }
    public String getDisease(){
        return disease;
    }
    public int getAge(){
        return age;
    }
    public void display(){
        System.out.println("patient id:"+patientId);
        System.out.println("name:"+name);
        System.out.println("disease:"+disease);
        System.out.println("age:"+age);
    }
}