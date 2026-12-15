import java.util.Scanner;
class employee{
    int id;
    String name;
    double salary;
    double annual;
    double bonus;

    void input(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter employee id: ");
        id= sc.nextInt();
        sc.nextLine();
        System.out.print("enter employee name: ");
        name= sc.nextLine();
        System.out.print("enter monthly salary: ");
        salary= sc.nextDouble();
    }

    void calculate(){
        annual=salary*12;

        if(salary >= 30000){
            bonus=annual*0.10;
        }else{
            bonus=0;
        }
    }

    void display(){
        System.out.println("id: "+ id);
        System.out.println("name: "+ name);
        System.out.println("monthly salary: "+ salary);
        System.out.println("annual salary: "+ annual);
        System.out.println("bonus: "+ bonus);

        if(salary >= 30000){
            System.out.println("eligible for bonus");
        }
        else{
            System.out.println("not eligible for bonus");
        }
    }
}

public class tutorial4_3{
    public static void main(){
        employee arr[] = new employee[5];

        for(int i=0; i<5; i++){
            arr[i]= new employee();
            arr[i].input();
            arr[i].calculate();
        }

        for(int i=0; i<5; i++){
            System.out.println("\nemployee "+(i+1));
            arr[i].display();
        }
    }
}