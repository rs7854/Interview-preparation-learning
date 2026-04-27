package JavaTopics.MultiThreading.SynchronizationTools;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CountDownLatchExp1 {

    static void callProfileService() throws InterruptedException {
        Thread.sleep(2000);
    }

    static void callOrderService() throws InterruptedException {
        Thread.sleep(2000);
    }

    static void callPaymentService() throws InterruptedException {
        Thread.sleep(2000);
    }


    public static void main(String[] args) throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(3);
        CountDownLatch latch = new CountDownLatch(3);

        executor.submit(() -> {
            try {
                callProfileService();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            latch.countDown();
            System.out.println("after calling callProfileService:"+latch.getCount());
        });

        executor.submit(() -> {
            try {
                callOrderService();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            latch.countDown();
            System.out.println("after calling callOrderService:"+latch.getCount());
        });

        executor.submit(() -> {
            try {
                callPaymentService();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            latch.countDown();
            System.out.println("after calling callPaymentService:"+latch.getCount());
        });

        // Wait until all 3 services finish
        latch.await();  // Main thread blocks here

        System.out.println("All services responded. Now continue processing.");
        executor.shutdown();

    }
}
