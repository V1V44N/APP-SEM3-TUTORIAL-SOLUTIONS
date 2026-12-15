import java.util.Scanner;

class marks{
    int m1,m2,m3;
    void store(){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter mark 1:");
        m1=sc.nextInt();
        
        System.out.print("enter mark 2:");
        m2=sc.nextInt();
        
        System.out.print("enter mark 3:");
        m3=sc.nextInt();
    }

    void calc(){
        int tot=m1+m2+m3;
        float avg= tot/3;
        System.out.print("total: "+ tot+ "\naverage:" + avg);
    }
};
public class tutorial2_7{
    public static void main(){
        marks m= new marks();
        m.store();
        m.calc();
    }
}