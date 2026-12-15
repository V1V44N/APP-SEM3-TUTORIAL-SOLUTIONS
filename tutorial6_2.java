import java.util.Scanner;

interface Payment{
    void pay(double amt);
};

class Creditcard implements Payment{
    public void pay(double amt){
        System.out.print("\npayment by credit card\n");
        System.out.println(amt+" paid by credit card");
    }
};

class netbank implements Payment{
    public void pay(double amt){
        System.out.print("\npayment by net banking\n");
        System.out.println(amt+" paid by net banking");
    }
};

class Upi implements Payment{
    public void pay(double amt){
        System.out.print("\npayment by unified payment interface\n");
        System.out.println(amt+" paid by upi");
    }  
};


public class tutorial6_2 {
    public static void main(){
        Creditcard cc= new Creditcard();
        cc.pay(10000.0);
        netbank n= new netbank();
        n.pay(10000.0);
        Upi u= new Upi();
        u.pay(10000.0);
    }

}
