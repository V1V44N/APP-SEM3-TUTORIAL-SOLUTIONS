import java.util.Scanner;
public class APP5{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("enter seat number:");
        n=sc.nextInt();
        if (n%2==0){
            System.out.println("even");
        }
        else{
            System.out.print("odd");
        }
        sc.close();
    }
}