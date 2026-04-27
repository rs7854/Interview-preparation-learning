package JavaTopics.MultiThreading.ForkJoinPool;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class MultiProducerConsumer {

    public static void main(String[] args) {
        int numProducers = 5;
        int numConsumers = 5;
        int itemsPerProducer = 4; // total items = 5 * 4 = 20

        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(10); // bounded queue of size 10

        // Start Producer Threads
        for (int i = 1; i <= numProducers; i++) {
            final int producerId = i;
            Thread producer = new Thread(() -> {
                try {
                    for (int j = 1; j <= itemsPerProducer; j++) {
                        int item = producerId * 100 + j; // just to differentiate items
                        queue.put(item); // blocks if full
                        System.out.println("🔵 Producer " + producerId + " produced: " + item);
                        Thread.sleep(100); // simulate time
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Producer-" + i);
            producer.start();
        }

        // Start Consumer Threads
        for (int i = 1; i <= numConsumers; i++) {
            final int consumerId = i;
            Thread consumer = new Thread(() -> {
                try {
                    while (true) {
                        Integer item = queue.take(); // blocks if empty
                        System.out.println("🟢 Consumer " + consumerId + " consumed: " + item);
                        Thread.sleep(200); // simulate processing time
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Consumer-" + i);
            consumer.start();
        }
    }
}
