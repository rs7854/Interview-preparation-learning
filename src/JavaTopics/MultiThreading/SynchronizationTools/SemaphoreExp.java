package JavaTopics.MultiThreading.SynchronizationTools;

import java.util.concurrent.Semaphore;

public class SemaphoreExp {


    public static void main(String[] args) {

        Semaphore semaphore = new Semaphore(2);

        Runnable task = ()->{
            try {
                System.out.println(Thread.currentThread().getName() + " waiting for permit...");
                semaphore.acquire();  // Try to enter
                System.out.println(Thread.currentThread().getName() + " got permit!");

                Thread.sleep(5000);  // Simulate work

            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                System.out.println(Thread.currentThread().getName() + " releasing permit.");
                semaphore.release();  // Leave
            }

        };

        for(int i=1;i<=5;i++){
            new Thread(task,"Thread-"+i).start();
        }

    }
}
