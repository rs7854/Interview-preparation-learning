package JavaTopics.MultiThreading.InterThreadCommunication.producesConsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProducerConsumerMulti {

    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity = 5;  // shared bounded buffer

    public void produce(int producerId) throws InterruptedException {
        int value = 0;
        while(true){
            synchronized (this){
                while(buffer.size()==capacity){
                    System.out.println("Producer-" + producerId + " waiting, buffer full");
                    wait(); // wait if buffer is full
                }

                buffer.add(value);
                System.out.println("Producer-" + producerId + " produced: " + value++);
                notifyAll(); // notify all consumers
            }
            Thread.sleep(5000); // simulate production time
        }
    }


    public void consume(int consumerId) throws InterruptedException{

        while(true){
            synchronized (this){
                while(buffer.isEmpty()){
                    System.out.println("Consumer-" + consumerId + " waiting, buffer empty");
                    wait(); // wait if buffer is empty
                }
                int value = buffer.poll();
                System.out.println("Consumer-" + consumerId + " consumed: " + value);
                notifyAll(); // notify all producers
            }
            Thread.sleep(5000);
        }

    }




    public static void main(String[] args) {

        ProducerConsumerMulti pc = new ProducerConsumerMulti();
        ExecutorService executor = Executors.newFixedThreadPool(5); // total thread pool

        // Submit 2 producers
        for (int i = 1; i <= 2; i++) {
            final int producerId = i;
            executor.submit(() -> {
                try {
                    pc.produce(producerId);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        // Submit 3 consumers
        for (int i = 1; i <= 3; i++) {
            final int consumerId = i;
            executor.submit(() -> {
                try {
                    pc.consume(consumerId);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }

    }
}

/*

  public static void main(String[] args) {
        ProducerConsumerMulti pc = new ProducerConsumerMulti();

        // 2 producers
        for (int i = 1; i <= 2; i++) {
            final int producerId = i;
            new Thread(() -> {
                try {
                    pc.produce(producerId);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }

        // 3 consumers
        for (int i = 1; i <= 3; i++) {
            final int consumerId = i;
            new Thread(() -> {
                try {
                    pc.consume(consumerId);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }
    }
 */