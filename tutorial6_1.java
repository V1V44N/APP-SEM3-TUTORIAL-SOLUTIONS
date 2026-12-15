import java.util.Scanner;
class vehicle{
    int vnum, speed;
    String brand;
    vehicle(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter vehicle number:");
        vnum=sc.nextInt();
        System.out.print("enter top speed:");
        sc.nextLine();
        speed=sc.nextInt();
        System.out.print("enter brand:");
        sc.nextLine();
        brand=sc.nextLine();
    }
    void displaydetails(){
        System.out.print( "vehicle number: "+vnum);
        System.out.print("top speed: "+ speed);
        System.out.print("brand: "+ brand);
    }
};

class car extends vehicle{
    Scanner sc= new Scanner(System.in);
    int numberofdoors;
    car(){
        System.out.print("enter number of doors:");
        numberofdoors=sc.nextInt();
    }
    @Override
    void displaydetails(){
        System.out.println("\nbike details:\n");
        System.out.println( "vehicle number: "+vnum);
        System.out.println("top speed: "+ speed);
        System.out.println("brand: "+ brand);
        System.out.println("number of doors: "+ numberofdoors);
    }

};

class bike extends vehicle{
    Scanner sc= new Scanner(System.in);
    boolean hasgear;
    bike(){
        System.out.print("does the bike have gear:");
        hasgear=sc.nextBoolean();
    }
    @Override
    void displaydetails(){
        System.out.println("\nbike details:\n");
        System.out.println( "vehicle number: "+vnum);
        System.out.println("top speed: "+ speed);
        System.out.println("brand: "+ brand);
        System.out.println("presence of gear: "+hasgear);
    }

};

public class tutorial6_1 {
    public static void main(){
        vehicle c= new car();
        c.displaydetails();
        vehicle b= new bike();
        b.displaydetails();
    }
}
