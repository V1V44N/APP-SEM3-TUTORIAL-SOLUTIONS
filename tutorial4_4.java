import java.util.Scanner;
class patient{
    String name;
    double fee;
    double discount;
    double finalamt;

    patient(String name, double fee){
        this.name=name;
        this.fee=fee;
    }

    void calculate(double fee){
        if(fee >= 2000){
            discount=fee*0.10;
        }else{
            discount=fee*0.05;
        }
        finalamt=fee-discount;
    }

    void display(){
        System.out.println("Patient Name: "+ name);
        System.out.println("Original Fee: "+ fee);
        System.out.println("Discount: "+ discount);
        System.out.println("Final Amount: "+ finalamt);
    }
}

public class tutorial4_4{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        patient arr[] = new patient[5];

        for(int i=0; i<5; i++){
            System.out.println("\nenter patient "+(i+1));
            System.out.print("enter patient name: ");
            String name=sc.nextLine();
            System.out.print("enter consultation fee: ");
            double fee=sc.nextDouble();
            sc.nextLine();

            arr[i]=new patient(name,fee);
            arr[i].calculate(fee);
        }
        for(int i=0; i<5; i++){
            System.out.println("\npatient "+(i+1));
            arr[i].display();
        }
    }
}