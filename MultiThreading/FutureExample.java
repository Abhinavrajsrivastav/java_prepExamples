package MultiThreading;

import java.util.concurrent.*;

public class FutureExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<Integer> task = () -> {
            Thread.sleep(2000);
            return 42;
        };

        Future<Integer> future = executor.submit(task);

        System.out.println("Is task done? " + future.isDone());

        Integer result = future.get();  // waits for the result
        System.out.println("Result: " + result);

        System.out.println("Is task done? " + future.isDone());
        executor.shutdown();
    }
}
