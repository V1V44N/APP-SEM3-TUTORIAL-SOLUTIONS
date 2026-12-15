import java.util.Scanner;
public class APP2a{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        int a,b;
        System.out.print("enter 2 nos:");
        a= sc.nextInt();
        b=sc.nextInt();
        int t;
        t=a;
        a=b;
        b=t;
        System.out.println("swapping using temporary variable:"+a+" "+b);
        sc.close();
        
    }
}