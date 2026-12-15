import java.util.Scanner;
class student{
    String name;
    String regno;
    String dept;
    float cgpa;

    void display(){
        System.out.println("name:"+ name);
        System.out.println("regno:"+ regno);
        System.out.println("dept:"+ dept);
        System.out.println("cgpa:"+ cgpa);
    }
};

public class tutorial2_1{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        student s= new student();
        s.name= sc.nextLine();
        s.regno=sc.nextLine();
        s.dept= sc.nextLine();
        s.cgpa= sc.nextFloat();

        s.display();
    }
}