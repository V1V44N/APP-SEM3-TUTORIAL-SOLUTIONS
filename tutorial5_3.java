import java.util.Scanner;

interface payment{
    void makePayment(int amount);
}

class upi implements payment{
    void input(){
        System.out.println("payment through UPI");
    }

    public void makePayment(int amount){
        System.out.println("amount paid: "+amount);
        System.out.println("payment made through UPI.");
    }
}

class creditcard implements payment{
    public void makePayment(int amount){
        System.out.println("amount paid: "+amount);
        System.out.println("payment made through Credit Card.");
    }
}

class netbanking implements payment{
    public void makePayment(int amount){
        System.out.println("amount paid: "+amount);
        System.out.println("payment made through Net Banking.");
    }
}

class paymentdetails{
    Scanner sc= new Scanner(System.in);

    void process(){
        System.out.print("enter amount:");
        int amount= sc.nextInt();

        System.out.println("1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Net Banking");
        System.out.print("enter choice:");
        int choice= sc.nextInt();

        payment p;

        if(choice==1){
            p= new upi();
        }
        else if(choice==2){
            p= new creditcard();
        }
        else{
            p= new netbanking();
        }

        p.makePayment(amount);
    }
}

public class tutorial5_3{
    public static void main(String args[]){
        paymentdetails p= new paymentdetails();
        p.process();
    }
}