package JavaTopics.MultiThreading.SynchronizationTools;

import java.util.concurrent.*;

public class CyclicBarrierExp1 {

    static void callService(String name, CyclicBarrier barrier) {
        try {
            System.out.println(name + " is calling...");
            Thread.sleep(2000);
            System.out.println(name + " finished API call");
            barrier.await(); // Wait until all threads reach this point
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            System.out.println("All 3 services reached the barrier. Continue processing...");
        });

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(() -> callService("ProfileService", barrier));
        executor.submit(() -> callService("OrderService", barrier));
        executor.submit(() -> callService("PaymentService", barrier));

        executor.shutdown();
    }
}
