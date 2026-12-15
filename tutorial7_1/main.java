import Student.student;
import Course.course;
import java.util.Scanner;

public class main{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter name:");
        String name= sc.nextLine();
        System.out.print("enter reg no:");
        String regno=sc.nextLine();
        System.out.print("enter age:");
        int age= sc.nextInt();
        student s= new student(name, regno,age);
        course c= new course();
        s.display();
        c.display();
        sc.close();
    }
}