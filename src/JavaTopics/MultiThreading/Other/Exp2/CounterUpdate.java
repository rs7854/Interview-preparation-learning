package JavaTopics.MultiThreading.Other.Exp2;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class CounterUpdate {

     AtomicInteger counter = new AtomicInteger(0);


    public static void main(String[] args) throws InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(10);
        CounterUpdate c = new CounterUpdate();
        CountDownLatch latch = new CountDownLatch(20);
        for(int i=1;i<=20;i++){
            final Integer threadId= i;
            executorService.submit(new Runnable() {
                @Override
                public void run() {
                    int newVal = c.counter.incrementAndGet();
                    System.out.println("Thread " + threadId + " incremented counter to " + newVal);
                    latch.countDown();
                }
            });
        }
        latch.await(); // wait until all threads call countDown()
        System.out.println("✅ All threads completed. Final counter value: " + c.counter.get());


        executorService.shutdown();

    }
}
