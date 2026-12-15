class orderprocessing extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("THREAD NAME: " + getName()
                    + "\nTHREAD PRIORITY: " + getPriority());
            System.out.println("PROCESSING CUSTOMER ORDER " + i);
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println("THREAD NAME: " + getName() + "\nTHREAD PRIORITY: " + getPriority());
                System.out.println("PROCESSING CUSTOMER ORDER " + i);
            }
        }
    }
}


class deliverytracking extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("THREAD NAME: " + getName() + "\nTHREAD PRIORITY: " + getPriority());
            System.out.println("TRACKING DELIVERY LOCATION");
            try {
                Thread.sleep(2000);
            }
            catch (InterruptedException e) {
                System.out.println("THREAD NAME: " + getName() + "\nTHREAD PRIORITY: " + getPriority());
                System.out.println("TRACKING DELIVERY LOCATION");
            }
        }
    }
}


class notification extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("THREAD NAME: " + getName() + "\nTHREAD PRIORITY: " + getPriority());
            System.out.println("SENDING ORDER STATUS NOTIFICATION");
            try {
                Thread.sleep(3000);
            }
            catch (InterruptedException e) {
                System.out.println("THREAD NAME: " + getName() + "\nTHREAD PRIORITY: " + getPriority());
                System.out.println("SENDING ORDER STATUS NOTIFICATION");
            }
        }
    }
}


public class tutorial8_2 {
    public static void main() {
        orderprocessing o = new orderprocessing();
        deliverytracking d = new deliverytracking();
        notification n = new notification();
        o.setName("ORDER PROCESSING");
        d.setName("DELIVERY TRACKING");
        n.setName("NOTIFICATION");
        o.setPriority(Thread.MAX_PRIORITY);
        d.setPriority(Thread.NORM_PRIORITY);
        n.setPriority(Thread.MIN_PRIORITY);
        o.start();
        d.start();
        n.start();
    }
}