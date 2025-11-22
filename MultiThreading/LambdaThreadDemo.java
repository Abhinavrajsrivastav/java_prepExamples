package MultiThreading;

public class LambdaThreadDemo {
    public static void main(String[] args) {

        Runnable task1 = () -> {
            String threadName = "Lambda-Thread-1";
            System.out.println(threadName + " is starting.");
            try {
                for (int i = 0; i < 3; i++) {
                    System.out.println(threadName + " is running. Count: " + i);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
            System.out.println(threadName + " is finished.");
        };

        Thread t1 = new Thread(task1, "T-One");
        t1.start();

        Thread t2 = new Thread(() -> {
            String threadName = "Lambda-Thread-2";
            System.out.println(threadName + " is starting.");
            try {
                for (int i = 0; i < 3; i++) {
                    System.out.println(threadName + " is running. Count: " + i);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
            System.out.println(threadName + " is finished.");
        }, "T-Two");

        t2.start();

        System.out.println("Main thread initiated all lambda threads.");
    }
}
