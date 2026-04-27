package JavaTopics.MultiThreading.WaysThreadCreation;

import java.time.LocalTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadDemo {

    public static void main(String[] args) {

        Thread t1 = new MyThread();
        t1.start();


        Thread t2 = new Thread(new MyRunnable());
        t2.start();


        // Method 3 - Using Fixed Thread Pool with 3 Threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            int taskId = i;
            executor.submit(() -> {
                System.out.println("ExecutorService Task " + taskId +
                        " executed by: " + Thread.currentThread().getName() +
                        " | Time: " + LocalTime.now());
            });
        }

        executor.shutdown();

//        ExecutorService executorService = Executors.newSingleThreadExecutor();
//        executorService.submit(()->System.out.println("Thread using ExecutorService: " + Thread.currentThread().getName()));
//        executorService.shutdown();
    }
}
