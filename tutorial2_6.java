import java.util.Scanner;

class employee{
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

public class tutorial2_6{
    public static void main(){
        employee s1= new employee();
        employee s2= new employee();
        
        System.out.println("employee 1");
        s1.store();
        System.out.println("employee 2");
        s2.store();
        System.out.println("details of both employees");
        s1.display();
        s2.display();
    }
}