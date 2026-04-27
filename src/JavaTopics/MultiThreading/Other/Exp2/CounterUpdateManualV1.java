package JavaTopics.MultiThreading.Other.Exp2;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class CounterUpdateManualV1 {

    public static void main(String[] args) throws InterruptedException {

        int threadsNum = 5;
        int tasksNum = 10;

        BlockingQueue<Runnable> taskQueue = new LinkedBlockingQueue<>();
        AtomicInteger counter = new AtomicInteger(0);

        for (int i = 0; i < threadsNum; i++) {
            Thread worker = new Thread(() -> {
                while (true) {
                    try {
                        Runnable task = taskQueue.take();
                        task.run();
                    } catch (InterruptedException e) {
                        break; // Exit loop if thread interrupted
                    }
                }
            });
            worker.start();
        }

        // Step 2: Submit 10 counter increment tasks
        for (int i = 1; i <= tasksNum; i++) {
            final int taskId = i;
            taskQueue.put(() -> {
                int value = counter.incrementAndGet();
                System.out.println("Task " + taskId + " incremented counter to " + value +
                        " by " + Thread.currentThread().getName());
            });
        }

        // Optional: Wait for all tasks to finish (for demonstration only)
        Thread.sleep(2000);

        System.out.println("✅ Final counter value: " + counter.get());


    }
}
