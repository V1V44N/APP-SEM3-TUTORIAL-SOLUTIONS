import java.util.Scanner;

class emergencyalert extends Thread{
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("THREAD NAME: "+ getName() + "\nTHREAD PRIRORITY :"+ getPriority());            
            System.out.println("EMERGENCY IN OT 204");
            try{
            Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println("THREAD NAME: "+ getName() + "\nTHREAD PRIRORITY :"+ getPriority());            
                System.out.println("EMERGENCY IN OT 204");
            }
        }
    }
}

class vitalmonitor extends Thread{
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("THREAD NAME: "+ getName() + "\nTHREAD PRIRORITY :"+ getPriority());            
            System.out.println("ALL PATIENTS ARE STABLE");
            try{
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                System.out.println("THREAD NAME: "+ getName() + "\nTHREAD PRIRORITY :"+ getPriority());            
                System.out.println("ALL PATIENTS ARE STABLE");
            }
        }
    }
}

class reportgenerator extends Thread{
    public void run(){
        for(int i=0;i<20;i++){
            System.out.println("THREAD NAME: "+ getName() + "\nTHREAD PRIRORITY :"+ getPriority());
            System.out.println("PATIENT IN ROOM "+ i +"IS STABLE");
            try{
                Thread.sleep(3000);
            }
            catch (InterruptedException e){
                System.out.println("THREAD NAME: "+ getName() + "\nTHREAD PRIRORITY :"+ getPriority());
                System.out.println("PATIENT IN ROOM "+ i +"IS STABLE");
            }
        }
    }
}

public class tutorial8_1{
    public static void main(){
        emergencyalert e= new emergencyalert();
        vitalmonitor v= new vitalmonitor();
        reportgenerator r= new reportgenerator();
        e.setName("EMERGENCY ALERT");
        v.setName("VITAL MONITOR");
        r.setName("REPORT GENERATOR");
        e.setPriority(Thread.MAX_PRIORITY);
        v.setPriority(Thread.MIN_PRIORITY);
        r.setPriority(2);
        e.start();
        v.start();
        r.start();
    }
}