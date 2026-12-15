import java.util.Scanner;
public class APP7{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        int s,a;
        System.out.print("enter salary:");
        s=sc.nextInt();
        System.out.print("enter allowance:");
        a=sc.nextInt();
        System.out.println("total salary: "+(s+a));

    }
}