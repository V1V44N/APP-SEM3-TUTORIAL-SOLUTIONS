// Runnable implementation for the examination tasks
class ExamActivity implements Runnable {
    private String activityName;
    private int interval; // Sleep interval in milliseconds

    // Constructor to set activity details
    public ExamActivity(String activityName, int interval) {
        this.activityName = activityName;
        this.interval = interval;
    }

    // Entry point for thread execution
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 3; i++) {
                // Display currently executing thread name and its activity
                System.out.println("[" + Thread.currentThread().getName() + 
                                   "] Activity: " + activityName + " (Cycle " + i + ")");
                
                // Pause thread execution to simulate task frequency
                Thread.sleep(interval);
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " was interrupted.");
        }
        System.out.println("[" + Thread.currentThread().getName() + "] Finished execution.");
    }
}

public class OnlineExamSystem {
    public static void main(String[] args) {
        // 1. Create Runnable task instances with distinct sleep intervals
        Runnable timerTask = new ExamActivity("Displaying Remaining Time", 1000);
        Runnable autoSaveTask = new ExamActivity("Auto-saving Answers", 2500);
        Runnable networkTask = new ExamActivity("Checking Network Connection", 4000);

        // 2. Create separate Thread objects for each task
        Thread t1 = new Thread(timerTask);
        Thread t2 = new Thread(autoSaveTask);
        Thread t3 = new Thread(networkTask);

        // 3. Assign suitable thread names using setName()
        t1.setName("Timer-Thread");
        t2.setName("AutoSave-Thread");
        t3.setName("NetworkCheck-Thread");

        // 4. Start concurrent execution
        System.out.println("--- Starting Online Examination System ---");
        t1.start();
        t2.start();
        t3.start();
    }
}