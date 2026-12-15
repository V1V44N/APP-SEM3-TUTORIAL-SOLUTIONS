import java.util.Scanner;
class bankaccount{
    private int balance;
    long num;
    String name;
    Scanner sc= new Scanner(System.in);
    bankaccount(){
        
        System.out.print("enter account holder name:");
        name= sc.nextLine();
        System.out.print("enter account number:");
        num= sc.nextInt();
        
    
    }

    void display(){
        System.out.println("account number: "+num );
        System.out.println("account holder name: "+name );
        System.out.println("account balance: "+balance );
        
    }

    int deposit(int bal){
        balance+=bal;
        display();
        return balance;
    }

    int withdraw(int bal){
        if (balance-bal<0){
            balance-=bal;
            display();
            return balance;
            
        }
        else{
            System.out.println("insufficent funds:");
            display();
            return balance;
        }
    }
};

public class tutorial5_1 {
    public static void main(){
        bankaccount v= new bankaccount();
        v.display();
        v.deposit(10000);
        v.withdraw(5000);
        System.out.print("enter amount to deposit:");
        Scanner sc= new Scanner(System.in);
        int ahh;
        ahh= sc.nextInt();
        v.deposit(ahh);
    }
}
