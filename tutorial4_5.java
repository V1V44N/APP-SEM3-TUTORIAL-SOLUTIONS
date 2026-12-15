import java.util.Scanner;
class ride{
    int no;
    String name;
    ride(int no, String name){
        this.no=no;
        this.name=name;
    }
}

public class tutorial4_5{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        ride arr[] = new ride[5];
        for(int i=0; i<5; i++){
            System.out.print("enter ride number: ");
            int no=sc.nextInt();
            sc.nextLine();
            System.out.print("enter ride name: ");
            String name=sc.nextLine();
            arr[i]=new ride(no,name);
        }
        for(int i=0; i<5; i++){
            System.out.print(arr[i].name+" : ");
            for(int j=0; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}