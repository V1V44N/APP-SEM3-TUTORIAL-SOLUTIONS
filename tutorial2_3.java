import java.util.Scanner;

class student{
    String name;
    int roll;

    void store(){
        Scanner sc= new Scanner(System.in);

        System.out.print("enter name:");
        name=sc.nextLine();
        System.out.print("enter roll number:");
        roll=sc.nextInt();
    }

    void display(){
        System.out.println("name:"+ name);
        System.out.println("roll:"+ roll);
    }
};

public class tutorial2_3{
    public static void main(){
        student s= new student();
        s.store();
        s.display();
    }
}