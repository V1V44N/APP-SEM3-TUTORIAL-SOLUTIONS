import java.util.Scanner;

class student{
    int roll;
    String name;
    int marks[] = new int[3];
    double att;
    int total;
    double avg;

    void input(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter roll number: ");
        roll= sc.nextInt();
        sc.nextLine();
        System.out.print("enter student name: ");
        name= sc.nextLine();

        for(int i=0; i<3; i++){
            System.out.print("enter mark "+(i+1)+": ");
            marks[i]= sc.nextInt();
        }
        System.out.print("enter attendance percentage: ");
        att= sc.nextDouble();
    }

    void calculate(){
        total=0;

        for(int i=0; i<3; i++){
            total=total+marks[i];
        }

        avg=total/3.0;
    }

    void display(){
        System.out.println("roll number: "+ roll);
        System.out.println("name: "+ name);
        System.out.println("total marks: "+ total);
        System.out.println("average: "+ avg);
        System.out.println("attendance: "+ att+"%");
        if(avg >= 50){
            System.out.println("pass");
        }else{
            System.out.println("fail");
        }

        if(avg >= 75 && att >= 80){
            System.out.println("eligible for scholarship");
        }else{
            System.out.println("not eligible for scholarship");
        }

        if(avg >= 85){
            System.out.println("performance: Excellent");
        }
        else{
            System.out.println("performance: Good");
        }
    }
}

public class tutorial4_2{
    public static void main(){
        student arr[] = new student[5];
        for(int i=0; i<5; i++){
            arr[i]= new student();
            arr[i].input();
            arr[i].calculate();
        }
        double high=arr[0].avg;
        int pos=0;
        for(int i=0; i<5; i++){
            System.out.println("\nstudent "+(i+1));
            arr[i].display();
            if(arr[i].avg > high){
                high=arr[i].avg;
                pos=i;
            }
        }

        System.out.println("\nhighest average");
        System.out.println(arr[pos].name);
        System.out.println(+arr[pos].roll);
        System.out.println(+arr[pos].avg);
    }
}