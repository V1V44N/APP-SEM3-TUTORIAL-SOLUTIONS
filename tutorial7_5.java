class junction extends Thread{
    int delay;
    String[] status= {"heavy traffic","moderate traffic","light traffic"};
    junction(int delay){
        this.delay=delay;
    }
    public void run(){
        for(int i=0;i<3;i++){
            System.out.println(getName()+" - traffic status: "+status[i]);
            try{
                Thread.sleep(delay);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

public class tutorial7_5{
    public static void main(String[] args){
        junction j1= new junction(1000);
        junction j2= new junction(1500);
        junction j3= new junction(2000);

        j1.setName("junction 1");
        j2.setName("junction 2");
        j3.setName("junction 3");

        j1.start();
        j2.start();
        j3.start();
    }
}