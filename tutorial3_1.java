import java.util.Scanner;
public class tutorial3_1 {
    public static void main(){
        int tot=0;
        int arr[]= new int[5];
        Scanner sc= new Scanner(System.in);
        for(int i=0;i<5;i++){
            System.out.print("enter price of object "+ (i+1) +":");
            arr[i]= sc.nextInt();
            tot+=arr[i];
        }
        System.out.println("total bill: "+ tot);
        if (tot>5000){
            System.out.println("Discount Applicable");
        }
        else{
            System.out.println("No Discount");

        }
    }
}
