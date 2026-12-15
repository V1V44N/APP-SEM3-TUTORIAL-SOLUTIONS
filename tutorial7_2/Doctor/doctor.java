package Doctor;

public class doctor {
    private int doctorId;
    private String name;
    private String specialization;
    private double consultationFee;
    public doctor(int doctorId, String name, String specialization, double consultationFee){
        this.doctorId=doctorId;
        this.name=name;
        this.specialization=specialization;
        this.consultationFee=consultationFee;
    }
    public int getDoctorId(){
        return doctorId;
    }
    public String getName(){
        return name;
    }
    public String getSpecialization(){
        return specialization;
    }
    public double getConsultationFee(){
        return consultationFee;
    }
    public void display(){
        System.out.println("doctor id:"+doctorId);
        System.out.println("name:"+name);
        System.out.println("specialization:"+specialization);
        System.out.println("consultation fee:"+consultationFee);
    }
}