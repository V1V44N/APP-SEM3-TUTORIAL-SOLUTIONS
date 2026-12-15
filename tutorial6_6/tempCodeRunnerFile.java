import accounts.*;
import payments.*;
import security.OnlineTransaction;

public class Main {

    public static void main(String[] args) {

        

        Account acc;

        acc = new SavingsAccount(
                101,
                "Vivaan",
                50000,
                7.5
        );

        acc.displayDetails();

        acc = new CurrentAccount(
                102,
                "Rahul",
                75000,
                25000
        );

        acc.displayDetails();


        

        Payment p;

        p = new UPIPayment();
        p.pay(5000);

        p = new CardPayment();
        p.pay(3000);


        

        UPIPayment upi = new UPIPayment();

        upi.pay(10000);
        upi.verifyPayment();




        if (p instanceof OnlineTransaction) {
            System.out.println("Card payment is an online transaction.");
        }

        if (upi instanceof OnlineTransaction) {
            System.out.println("UPI payment is an online transaction.");
        }
    }
}