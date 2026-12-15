import Doctor.doctor;
import Patient.patient;
import java.util.Scanner;

public class main{
    // static String findSpecialization(String disease){
    //     if(disease.equalsIgnoreCase("heart disease") || disease.equalsIgnoreCase("chest pain"))
    //         return "Cardiologist";
    //     else if(disease.equalsIgnoreCase("skin allergy") || disease.equalsIgnoreCase("rash"))
    //         return "Dermatologist";
    //     else if(disease.equalsIgnoreCase("fever") || disease.equalsIgnoreCase("cold"))
    //         return "General Physician";
    //     else
    //         return "none";
    // }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.print("enter number of doctors:");
        int n= sc.nextInt();
        doctor[] d= new doctor[n];
        for(int i=0;i<n;i++){
            System.out.println("enter details of doctor "+(i+1));
            System.out.print("enter doctor id:");
            int id= sc.nextInt();
            sc.nextLine();
            System.out.print("enter name:");
            String name= sc.nextLine();
            System.out.print("enter specialization:");
            String spec= sc.nextLine();
            System.out.print("enter consultation fee:");
            double fee= sc.nextDouble();
            d[i]= new doctor(id,name,spec,fee);
        }

        System.out.print("enter number of patients:");
        int m= sc.nextInt();
        patient[] p= new patient[m];
        for(int i=0;i<m;i++){
            System.out.println("enter details of patient "+(i+1));
            System.out.print("enter patient id:");
            int id= sc.nextInt();
            sc.nextLine();
            System.out.print("enter name:");
            String name= sc.nextLine();
            System.out.print("enter disease:");
            String disease= sc.nextLine();
            System.out.print("enter age:");
            int age= sc.nextInt();
            p[i]= new patient(id,name,disease,age);
        }

        int[] count= new int[n];
        for(int i=0;i<m;i++){
            System.out.println("\npatient details");
            p[i].display();
        }
        sc.close();
    }
}