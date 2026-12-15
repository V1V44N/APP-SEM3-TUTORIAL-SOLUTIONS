import java.util.Scanner;

abstract class product{
    int pid;
    String name;
    double price;

    product(){
        Scanner sc= new Scanner(System.in);

        System.out.print("enter product id:");
        pid= sc.nextInt();
        sc.nextLine();

        System.out.print("enter product name:");
        name= sc.nextLine();

        System.out.print("enter product price:");
        price= sc.nextDouble();
    }

    abstract double calculateDiscount();

    void display(){
        double discount= calculateDiscount();
        double finalprice= price-discount;

        System.out.println("product id: "+pid);
        System.out.println("product name: "+name);
        System.out.println("product price: "+price);
        System.out.println("discount: "+discount);
        System.out.println("final price: "+finalprice);
    }
}

class electronics extends product{
    double calculateDiscount(){
        return price*0.10;
    }
}

class clothing extends product{
    double calculateDiscount(){
        return price*0.20;
    }
}

class books extends product{
    double calculateDiscount(){
        return price*0.15;
    }
}

public class tutorial5_4{
    public static void main(String args[]){
        product p;

        Scanner sc= new Scanner(System.in);

        System.out.println("1. electronics");
        System.out.println("2. clothing");
        System.out.println("3. books");

        System.out.print("enter choice:");
        int choice= sc.nextInt();

        if(choice==1)
            p= new electronics();
        else if(choice==2)
            p= new clothing();
        else
            p= new books();

        p.display();
    }
}