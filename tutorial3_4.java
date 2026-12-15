import java.util.Scanner;

class registry{
    String model;
    int price;
    Scanner sc= new Scanner(System.in);
    registry(){
        System.out.print("enter model name:");
        model=sc.nextLine();
        System.out.print("\nenter price:");
        price=sc.nextInt();
    }
    registry(String n){
        model=n;
        System.out.print("\nenter price:");
        price=sc.nextInt();
    }

    registry(String n, int p){
        model=n;
        price=p;
    }

    void display(){
        System.out.println("model: "+ model);
        System.out.println("price: "+ price);
        
    }
};

public class tutorial3_4 {
    public static void main(){
        System.out.println("enter details for first car:");
        registry toyota = new registry();
        Scanner sc= new Scanner(System.in);

        System.out.print("enter model of car 2:");
        String n= sc.nextLine();
        registry bmw = new registry(n);

        System.out.print("\n enter model of car 3:");
        String m=sc.nextLine();
        System.out.print("\n enter price of car 3:");
        int p =sc.nextInt();
        registry audi= new registry(m,p);

        System.out.println("details of all 3 cars");
        System.out.println("car 1:");
        toyota.display();
        System.out.println("car 2:");
        bmw.display();
        System.out.println("car 3:");
        audi.display();
    }
}
