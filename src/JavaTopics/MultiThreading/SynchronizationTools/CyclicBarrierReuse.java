package JavaTopics.MultiThreading.SynchronizationTools;

import java.util.concurrent.*;

public class CyclicBarrierReuse {

    public static void main(String[] args) {

        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            System.out.println("All threads reached barrier. Go!");
        });

        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable task = () -> {
            for (int i = 1; i <= 3; i++) {
                try {
                    System.out.println(Thread.currentThread().getName() + " reached step " + i);
                    Thread.sleep(1000);
                    barrier.await(); // wait for others
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };

        executor.submit(task);
        executor.submit(task);
        executor.submit(task);

        executor.shutdown();
    }
}
