import java.util.Scanner;

class library{
    String title;
    String author;
    int price;

    void display(){
        System.out.println("title:"+ title);
        System.out.println("author:"+ author);
        System.out.println("price:"+ price);
    }
};

public class tutorial2_2 {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        library s= new library();
        System.out.print("enter title:");
        s.title= sc.nextLine();
        System.out.print("enter author:");
        s.author=sc.nextLine();
        System.out.print("enter price:");
        s.price= sc.nextInt();

        s.display();
    }
}