class remainingtime implements Runnable{
    public void run(){
        for(int i=3;i>=1;i--){
            System.out.println(Thread.currentThread().getName()+" - displaying remaining time: "+i+" minutes left");
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

class autosave implements Runnable{
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName()+" - auto-saving student's answers");
            try{
                Thread.sleep(1500);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

class networkcheck implements Runnable{
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName()+" - checking network connection");
            try{
                Thread.sleep(2000);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

public class tutorial7_3{
    public static void main(String[] args){
        Thread t1= new Thread(new remainingtime());
        Thread t2= new Thread(new autosave());
        Thread t3= new Thread(new networkcheck());

        t1.setName("timer thread");
        t2.setName("autosave thread");
        t3.setName("network thread");

        t1.start();
        t2.start();
        t3.start();
    }
}