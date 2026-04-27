package Practice;

import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable {

    BlockingQueue<Integer> queue;
    Integer threadId;

    public Consumer(Integer threadId, BlockingQueue<Integer> queue) {
        this.queue = queue;
        this.threadId = threadId;
    }


    @Override
    public void run() {

        try {
            while (true) {
                int value = queue.take();
                System.out.println("ConsumerId: " + threadId + " Consumed:" + value);
                Thread.sleep(3000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
}
