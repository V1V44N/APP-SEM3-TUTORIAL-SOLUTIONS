import java.util.Scanner;
public class tutorial3_2 {
    public static void main(){

        int present=0;
        int arr[]= new int[7];
        Scanner sc= new Scanner(System.in);
        for (int i=0;i<7;i++){
            System.out.print("day "+(i+1)+ ":");
            arr[i]=sc.nextInt();
            if (arr[i]==1){
                present+=1;
            }
        }
        double a= present*100.0/7.0 ;
        if (a>=75){
            System.out.println(a+"\nEligible for Exam");

        }
        else{
            System.out.println(a+"\nNot Eligible");
        }
    }
    
}

