package MultiThreading;

class SimpleRunnable implements Runnable {
    private String taskName;

    public SimpleRunnable(String name) {
        this.taskName = name;
        System.out.println("Creating Runnable task: " + taskName);
    }

    @Override
    public void run() {
        System.out.println("Running task: " + taskName);
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Task: " + taskName + ", Value: " + i);
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            System.out.println("Task " + taskName + " interrupted.");
        }
        System.out.println("Task " + taskName + " exiting.");
    }
}

public class RunnableDemo {
    public static void main(String[] args) {
        SimpleRunnable r1 = new SimpleRunnable("Task-A");
        SimpleRunnable r2 = new SimpleRunnable("Task-B");

        Thread tA = new Thread(r1);
        Thread tB = new Thread(r2);

        tA.start();
        tB.start();

        System.out.println("Main thread finished initiating Runnable tasks.");
    }
}