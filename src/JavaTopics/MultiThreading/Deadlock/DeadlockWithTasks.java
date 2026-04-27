package JavaTopics.MultiThreading.Deadlock;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DeadlockWithTasks {

    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Runnable task1 = () -> {
            synchronized (lockA) {
                System.out.println("Task1: Locked A");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (lockB) {
                    System.out.println("Task1: Locked B");
                }
            }
        };

        Runnable task2 = () -> {
            synchronized (lockB) {
                System.out.println("Task2: Locked B");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (lockA) {
                    System.out.println("Task2: Locked A");
                }
            }
        };

        executor.submit(task1);
        executor.submit(task2);
        executor.shutdown();
    }
}
