import java.util.Scanner;

public class cinema {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter age: ");
        int age=sc.nextInt();
        System.out.print("\nenter day: ");
        sc.nextLine();
        String day=sc.nextLine();
        float price=200;
        if(age>=60){
            price=120;
        }else if(age<=12){
            price=100;
        }

        if(day=="wednesday"){
            price*=0.8;
        }

        System.out.println("price= "+ price);
        

        
    }

}

