import java.util.Scanner;
public class APP6{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("enter mark:");
        n=sc.nextInt();
        if (n<50){
            System.out.println("fail");
        }
        else{
            System.out.print("pass");
        }
        sc.close();
    }
}