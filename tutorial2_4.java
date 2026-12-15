import java.util.Scanner;

class rectangle{
    int l , b;
    void store(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter length:");
        l= sc.nextInt();
        System.out.print("enter breadth:");
        b= sc.nextInt();
    }

    void display(){
        System.out.print("area:" + l*b);
    }
};

public class tutorial2_4{
    public static void main(){
        rectangle s= new rectangle();

        s.store();
        s.display();
    }
}