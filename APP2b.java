import java.util.Scanner;
public class APP2b{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        int a,b;
        System.out.print("enter 2 nos:");
        a= sc.nextInt();
        b=sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("swapping without temporary variable:"+a+" "+b);
        sc.close();
        
    }
}