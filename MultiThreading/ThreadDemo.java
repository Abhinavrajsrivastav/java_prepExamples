package MultiThreading;

class SimpleThread extends Thread {
    private String threadName;

    public SimpleThread(String name) {
        this.threadName = name;
        System.out.println("Creating " + threadName);
    }

    @Override
    public void run() {
        System.out.println("Running " + threadName);
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread: " + threadName + ", Count: " + i);
                Thread.sleep(50);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread " + threadName + " interrupted.");
        }
        System.out.println("Thread " + threadName + " exiting.");
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        SimpleThread t1 = new SimpleThread("Thread-1");
        SimpleThread t2 = new SimpleThread("Thread-2");

        t1.start();
        t2.start();

        System.out.println("Main thread finished initiating threads.");
    }
}