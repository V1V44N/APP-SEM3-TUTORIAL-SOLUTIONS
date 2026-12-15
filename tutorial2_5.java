import java.util.Scanner;

class student{
    String name;
    int age;

    void store(){
        Scanner sc= new Scanner(System.in);

        System.out.print("enter name:");
        name=sc.nextLine();
        System.out.print("enter age:");
        age=sc.nextInt();
    }

    void display(){
        System.out.println("name:"+ name);
        System.out.println("age:"+ age);
    }
};

public class tutorial2_5{
    public static void main(){
        student s1= new student();
        student s2= new student();
        
        System.out.println("student 1");
        s1.store();
        System.out.println("student 2");
        s2.store();
        System.out.println("details of both students");
        s1.display();
        s2.display();
    }
}