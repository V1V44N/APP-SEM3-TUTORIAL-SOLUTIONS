import java.util.Scanner;
class employee{
    employee(){
        Scanner sc= new Scanner(System.in);
        int id,sal;
        String name;
        System.out.print("enter employee id: ");
        id=sc.nextInt();
        sc.nextLine();
        System.out.print("enter name:");
        name=sc.nextLine();
        System.out.print("enter salary:");
        sal=sc.nextInt();
        System.out.println("employee id: "+id);
        System.out.println("name: "+name);
        System.out.println("salary: "+sal);

    }
};

public class tutorial3_3{
    public static void main(){
        employee v = new employee();
    }
    
}
