import java.util.Scanner;
public class APP4 {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        int a,b,c;
        System.out.println("enter 3 marks:");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        int r;
        r= a>b && a>c ? a : (b>a && b>c ? b : c);
        System.out.print("the highest mark is " + r);
        sc.close();
      }
}
