import java.util.Scanner;

abstract class shape{
    abstract double calculateArea();

    void display(){
        System.out.println("area: "+calculateArea());
    }
}

class circle extends shape{
    double radius;

    circle(){
        Scanner sc= new Scanner(System.in);

        System.out.print("enter radius:");
        radius= sc.nextDouble();
    }

    double calculateArea(){
        return Math.PI*radius*radius;
    }
}

class rectangle extends shape{
    double length;
    double breadth;

    rectangle(){
        Scanner sc= new Scanner(System.in);

        System.out.print("enter length:");
        length= sc.nextDouble();

        System.out.print("enter breadth:");
        breadth= sc.nextDouble();
    }

    double calculateArea(){
        return length*breadth;
    }
}

class triangle extends shape{
    double base;
    double height;

    triangle(){
        Scanner sc= new Scanner(System.in);

        System.out.print("enter base:");
        base= sc.nextDouble();

        System.out.print("enter height:");
        height= sc.nextDouble();
    }

    double calculateArea(){
        return 0.5*base*height;
    }
}

class shapedetails{
    Scanner sc= new Scanner(System.in);

    void process(){
        System.out.println("1. circle");
        System.out.println("2. rectangle");
        System.out.println("3. triangle");

        System.out.print("enter choice:");
        int choice= sc.nextInt();

        shape s;

        if(choice==1)
            s= new circle();
        else if(choice==2)
            s= new rectangle();
        else
            s= new triangle();

        s.display();
    }
}

public class tutorial5_5{
    public static void main(String args[]){
        shapedetails s= new shapedetails();
        s.process();
    }
}