import java.util.Scanner;
public class APP1{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter 1st number:");
        int a= sc.nextInt(); 
        System.out.println("enter 2nd number:");
        int b= sc.nextInt();
        int sum= a+b;
        int diff= a-b;
        int prod= a*b;
        int q= a/b;
        int r= a%b;
        System.out.println(sum +"\n"+ diff +"\n"+ prod +"\n"+ q +"\n"+ r);
        sc.close();


    }
}