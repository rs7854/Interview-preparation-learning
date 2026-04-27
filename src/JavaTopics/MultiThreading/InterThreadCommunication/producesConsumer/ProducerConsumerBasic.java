package JavaTopics.MultiThreading.InterThreadCommunication.producesConsumer;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerBasic  {

    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity = 5; // buffer can hold 1 item


    private void produce() throws InterruptedException{
        int value = 0;
        while(true){
            synchronized (this) {
                while(buffer.size()==capacity){
                    wait();
                }
                System.out.println("Produced: " + value);
                buffer.add(value++);
                notify(); // notify consumer
            }
            Thread.sleep(2000); // simulate time to produce
        }
    }

    private void consume() throws InterruptedException {

        while (true){
            synchronized (this){
                while (buffer.isEmpty()){
                    wait();
                }
                System.out.println("Consumed:" + buffer.poll());
                notify();
            }
            Thread.sleep(5000); // simulate time to consume
        }
    }


    public static void main(String[] args) {


        ProducerConsumerBasic pc = new ProducerConsumerBasic();

        Thread producer = new Thread(() -> {
            try {
                pc.produce();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                pc.consume();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        producer.start();
        consumer.start();
    }

}
