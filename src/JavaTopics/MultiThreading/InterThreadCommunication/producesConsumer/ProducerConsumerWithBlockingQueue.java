package JavaTopics.MultiThreading.InterThreadCommunication.producesConsumer;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProducerConsumerWithBlockingQueue {

    private static final int CAPACITY  = 5;
    private final BlockingQueue<Integer> buffer = new ArrayBlockingQueue<>(CAPACITY);

    public void produce(int producerId){
        int value=0;
        while(true){
            try{
                buffer.put(value); // blocks if queue is full
                System.out.println("Producer-" + producerId + " produced: " + value++);
                Thread.sleep(5000); // simulate production time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public void consume(int consumerId){
        while(true){
            try{
                int value = buffer.take();  // blocks if queue is empty
                System.out.println("Consumer-" + consumerId + " consumed: " + value);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public static void main(String[] args) {
        ProducerConsumerWithBlockingQueue pc = new ProducerConsumerWithBlockingQueue();
        ExecutorService executor = Executors.newFixedThreadPool(6); // 3 producers, 3 consumers

        // Start producers
        for (int i = 1; i <= 3; i++) {
            final int id = i;
            executor.submit(() -> pc.produce(id));
        }

        // Start consumers
        for (int i = 1; i <= 3; i++) {
            final int id = i;
            executor.submit(() -> pc.consume(id));
        }


    }

}
