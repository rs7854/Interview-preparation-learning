package JavaTopics.MultiThreading.Other.Exp2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class CounterUpdateManualV2 {


    private static final List<Runnable> tasks = new ArrayList<>();
    private static int currentTaskIndex = 0; // shared index
    private static final Object lock = new Object(); // for synchronizing task assignment

    public static void main(String[] args) throws InterruptedException {
        int numThreads = 5;
        int numTasks = 10;
        final AtomicInteger counter = new AtomicInteger(0);

        // Step 1: Prepare 10 tasks
        for (int i = 1; i <= numTasks; i++) {
            final int taskId = i;
            tasks.add(() -> {
                int newVal = counter.incrementAndGet();
                System.out.println("Task " + taskId + " incremented counter to " + newVal +
                        " by " + Thread.currentThread().getName());
            });
        }

        // Step 2: Create 5 threads
        List<Thread> workers = new ArrayList<>();

        for (int i = 0; i < numThreads; i++) {
            Thread worker = new Thread(() -> {
                while (true) {
                    Runnable task = getNextTask();
                    if (task == null) break;
                    task.run();
                }
            }, "Worker-" + i);
            workers.add(worker);
            worker.start();
        }

        // Step 3: Wait for all threads to finish
        for (Thread t : workers) {
            t.join();
        }

        System.out.println("✅ Final counter value: " + counter.get());
    }

    // Synchronized method to safely fetch next task
    private static Runnable getNextTask() {
        synchronized (lock) {
            if (currentTaskIndex < tasks.size()) {
                return tasks.get(currentTaskIndex++);
            } else {
                return null; // No more tasks
            }
        }
    }
}
