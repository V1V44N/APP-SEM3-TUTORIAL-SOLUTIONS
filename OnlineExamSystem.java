// Task 1: Display remaining time
class TimerTask implements Runnable {
    public void run() {
        try {
            for (int i = 5; i >= 1; i--) {
                System.out.println(Thread.currentThread().getName()
                        + " -> Remaining time: " + i + " minute(s)");
                Thread.sleep(1000);          // updates every 1 second
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " interrupted.");
        }
    }
}

// Task 2: Auto-save answers
class AutoSaveTask implements Runnable {
    public void run() {
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName()
                        + " -> Auto-saving student's answers (save #" + i + ")");
                Thread.sleep(1500);          // saves every 1.5 seconds
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " interrupted.");
        }
    }
}

// Task 3: Check network connection
class NetworkCheckTask implements Runnable {
    public void run() {
        try {
            for (int i = 1; i <= 2; i++) {
                System.out.println(Thread.currentThread().getName()
                        + " -> Checking network connection... Connected");
                Thread.sleep(2500);          // checks every 2.5 seconds
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " interrupted.");
        }
    }
}

public class OnlineExamSystem {
    public static void main(String[] args) {
        // Separate Thread objects, each wrapping a Runnable
        Thread timerThread   = new Thread(new TimerTask());
        Thread saveThread    = new Thread(new AutoSaveTask());
        Thread networkThread = new Thread(new NetworkCheckTask());

        // Assign names using setName()
        timerThread.setName("Timer-Thread");
        saveThread.setName("AutoSave-Thread");
        networkThread.setName("NetworkCheck-Thread");

        // Start all threads concurrently
        timerThread.start();
        saveThread.start();
        networkThread.start();

        // Wait for all to finish
        try {
            timerThread.join();
            saveThread.join();
            networkThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Exam session ended. All activities stopped.");
    }
}