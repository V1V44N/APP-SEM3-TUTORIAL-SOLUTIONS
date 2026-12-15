//import Thread;

class heart extends Thread{
    public void run(){
        Thread.currentThread().setPriority(10);
        Thread.currentThread().setName("heart");
        try{
            for(int i=0;i<10;i++){
                System.out.println(Thread.currentThread().getName());
                System.out.println("patient "+ i+ " heart checked");
                Thread.sleep(500);
            }
        }
        catch(InterruptedException e){
            System.out.println("error");
        }
    }
}

class meds extends Thread{
    public void run(){
        Thread.currentThread().setPriority(5);
        Thread.currentThread().setName("meds:");
        try{
            for(int i=0;i<5;i++){
                System.out.println(Thread.currentThread().getName());
                System.out.println( "patient "+ i+ " meds dispensed ");
                Thread.sleep(1000);
            }
        }
        catch(InterruptedException e){
            System.out.println("error");
        }
    }
}

class db extends Thread{
    public void run(){
        Thread.currentThread().setPriority(1);
        Thread.currentThread().setName("database Updation");
        try{
            for(int i=0;i<2;i++){
                System.out.println(Thread.currentThread().getName());
                System.out.println("database updated");
                Thread.sleep(2000);
            }
        }
        catch(InterruptedException e){
            System.out.println("error");
        }
    }
}

public class test{
    public static void main(){
        heart t1= new heart();
        meds t2= new meds();
        db t3= new db();
        t1.start();
        t2.start();
        t3.start();
        try{
            t1.join();
            t2.join();
            t3.join();
        }
        catch(InterruptedException e){
            System.out.println("error");
        }
        System.out.println("hospital monitoring cimplete");
    }
}
