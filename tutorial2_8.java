import java.util.Scanner;

class f{
    double c;
    void calc(){
        System.out.print("enter temperature:");
        Scanner sc= new Scanner(System.in);
        c=sc.nextInt();
        double f= 1.8*c + 32 ;
        System.out.println("temperature in celsius:"+ c + "\ntemperature in fahrenheit:"+ f);

    }

}

public class tutorial2_8 {
    public static void main(){
        f t = new f();
        t.calc();
    }
}
