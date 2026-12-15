package Course;
import java.util.Scanner;
public class course {
    int year;
    String degree;
    String sec;
    public course(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter year of study:");
        year= sc.nextInt();
        System.out.print("enter degree:");
        sc.nextLine();
        degree=sc.nextLine();
        System.out.print("enter section:");
        sec=sc.nextLine();
        sc.close();
    }
    public void display(){
        System.out.print("year of study: "+ year + "\ndegree: " + degree + "\nsection " + sec);
    }
}
