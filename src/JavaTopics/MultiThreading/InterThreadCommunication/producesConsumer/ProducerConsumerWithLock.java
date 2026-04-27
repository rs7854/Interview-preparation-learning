package JavaTopics.MultiThreading.InterThreadCommunication.producesConsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ProducerConsumerWithLock {

    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity = 5;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();


    public void produce(int producerId) throws InterruptedException {
        int value = 0;
        while (true) {
            lock.lock();
            try {
                while (buffer.size() == capacity) {
                    System.out.println("Producer-" + producerId + " waiting, buffer full");
                    notFull.await();
                }
                buffer.add(value);
                System.out.println("Producer-" + producerId + " produced: " + value++);
                notEmpty.signalAll();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            } finally {
                lock.unlock();
            }

            Thread.sleep(5000);
        }
    }


    public void consume(int consumerId) throws InterruptedException {
        while(true) {
            lock.lock();
            try{
                while(buffer.isEmpty()) {
                    System.out.println("Consumer-" + consumerId + " waiting, buffer empty");
                    notEmpty.await();
                }
                int value = buffer.poll();
                System.out.println("Consumer-" + consumerId + " consumed: " + value);
                notFull.signalAll();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }finally {
                lock.unlock();
            }

            Thread.sleep(5000);
        }

    }


    public static void main(String[] args) {
        ProducerConsumerWithLock pc = new ProducerConsumerWithLock();

        ExecutorService executorService = Executors.newFixedThreadPool(5);

        for(int i=1;i<=2;i++){
            final int procuderId = i;
            executorService.submit(()-> {
                try {
                    pc.produce(procuderId);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        for(int i=1;i<=2;i++){
            final int consumerId = i;
            executorService.submit(()-> {
                try {
                    pc.consume(consumerId);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }

    }




}
