import java.util.Scanner;

class employee{
    String name;
    int id;
    int salary;

    employee(){
        Scanner sc= new Scanner(System.in);

        System.out.print("enter employee name:");
        name= sc.nextLine();
        System.out.print("enter employee id:");
        id= sc.nextInt();
        System.out.print("enter basic salary:");
        salary= sc.nextInt();
    }

    int calculateSalary(){
        return salary;
    }

    void display(){
        System.out.println("employee name: "+name);
        System.out.println("employee id: "+id);
        System.out.println("salary: "+calculateSalary());
    }
}

class professor extends employee{
    int calculateSalary(){
        return salary+20000;
    }
}

class labassistant extends employee{
    int calculateSalary(){
        return salary+10000;
    }
}

class administrativestaff extends employee{
    int calculateSalary(){
        return salary+5000;
    }
}

public class tutorial5_2{
    public static void main(String args[]){
        employee p= new professor();
        employee l= new labassistant();
        employee a= new administrativestaff();

        System.out.println("\nprofessor:");
        p.display();
        System.out.println("\nlab assistant:");
        l.display();
        System.out.println("\nadministrative staff:");
        a.display();
    }
}