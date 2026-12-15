import java.util.Scanner;
public class APP3{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        int l,b;
        l=sc.nextInt();
        b=sc.nextInt();
        System.out.println("the area is "+ (l*b));
        sc.close();
    }
}