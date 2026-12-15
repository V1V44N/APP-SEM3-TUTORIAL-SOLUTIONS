import java.util.Scanner;
class product{
    int pid;
    String pname;
    int price;
    int quantity;
    double discount;
    void input(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter product id: ");
        pid= sc.nextInt();
        sc.nextLine();
        System.out.print("enter product name: ");
        pname= sc.nextLine();
        System.out.print("enter price: ");
        price= sc.nextInt();
        System.out.print("enter quantity: ");
        quantity= sc.nextInt();
    }
    void calculate(){
        discount=price*0.05;
        if(price*quantity >= 5000){
            discount=price*quantity*0.10;
        }
    }
    
    void display(){
        System.out.println("ID: "+ pid);
        System.out.println("Name: "+ pname);
        System.out.println("Total Price: "+ price * quantity);
        System.out.println("Discount: "+ discount);
        System.out.println("Final Price: "+ (price * quantity - discount));

    }
}

public class tutorial4_1 {
    public static void main(){
        product arr[] = new product[5];
        for(int i=0; i<5; i++){
            arr[i]= new product();
            arr[i].input();
            arr[i].calculate();
        }
        for(int i=0; i<5 ; i++){
            System.out.println("product "+ (i+1));
            arr[i].display();
        }
    }
}
