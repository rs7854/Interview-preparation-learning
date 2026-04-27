package JavaTopics.MultiThreading;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Practice {

    static final int max_cap = 5;
    private static Queue<Integer> queue;

    void produce(Integer producerId) throws InterruptedException {
        int value = 0;
        while (true) {
            synchronized (this) {

                while (queue.size() == max_cap) {
                    wait();
                }
                queue.add(value);
                System.out.println("ProducerId:" + producerId + " Produced:" + value++);
                Thread.sleep(1000);
                notifyAll();
            }
        }


    }

    void consume(Integer consumerId) throws InterruptedException {

        while (true) {
            synchronized (this) {
                while (queue.isEmpty()) {
                    wait();
                }
                int value = queue.poll();
                System.out.println("consumerId:" + consumerId + " consumed:" + value);
                Thread.sleep(1000);
                notifyAll();
            }
        }


    }


    public static void main(String[] args) {
        queue = new ArrayDeque<>(max_cap);

        Practice p = new Practice();
        ExecutorService executorService = Executors.newFixedThreadPool(6);

        for (int i = 0; i < 2; i++) {
            final int tempI = i;
            executorService.submit(() -> {
                try {
                    p.produce(tempI);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        for (int i = 0; i < 3; i++) {
            final int tempI = i;
            executorService.submit(() -> {
                try {
                    p.consume(tempI);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }



    }
}
