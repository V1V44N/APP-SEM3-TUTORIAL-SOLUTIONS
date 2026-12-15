import java.util.Scanner;

class calc{
    Scanner sc = new Scanner(System.in);
    void area(){
        System.out.print("\nenter radius:");
        float r=sc.nextInt();
        System.out.println("area of circle: "+ (3.14*r*r));
    }
    void area(int s){
        System.out.println("area of square: "+ s*s);
    }
    void area(int l, int b){
        System.out.println("area of rectangle: "+ l*b);
    }
};

public class tutorial3_5 {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        calc v= new calc();
        v.area();
        System.out.print("\nenter side of square:");
        int s=sc.nextInt();
        v.area(s);
        System.out.print("\nenter dimensions of rectangle");
        int l=sc.nextInt();
        int b=sc.nextInt();
        v.area(l,b);
    }
    
}

