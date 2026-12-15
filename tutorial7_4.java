class transaction implements Runnable{
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName()+" - processing transaction, execution count: "+i);
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

class balance implements Runnable{
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName()+" - updating balance, execution count: "+i);
            try{
                Thread.sleep(1500);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

class sms implements Runnable{
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName()+" - sending sms notification, execution count: "+i);
            try{
                Thread.sleep(2000);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

public class tutorial7_4{
    public static void main(String[] args){
        Thread t1= new Thread(new transaction());
        Thread t2= new Thread(new balance());
        Thread t3= new Thread(new sms());

        t1.setName("transaction thread");
        t2.setName("balance thread");
        t3.setName("sms thread");

        t1.start();
        t2.start();
        t3.start();
    }
}