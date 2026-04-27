package Practice;

import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {

    private BlockingQueue<Integer> queue;
    private final Integer threadId;
    int value = 0;

    public Producer(Integer threadId, BlockingQueue<Integer> queue) {
        this.queue = queue;
        this.threadId = threadId;
    }


    @Override
    public void run() {
        try {
            while (true) {
                queue.put(value);
                System.out.println("ProducerId: " + threadId + " Produced:" + value++);
                Thread.sleep(3000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
}
