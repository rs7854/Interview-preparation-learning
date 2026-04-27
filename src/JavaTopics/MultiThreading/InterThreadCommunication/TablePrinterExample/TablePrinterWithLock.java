package JavaTopics.MultiThreading.InterThreadCommunication.TablePrinterExample;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class TablePrinterWithLock {


    private int count = 1; // 2 x count
    private int threadTurn = 1;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition(); // shared condition for all threads


    public void print(int threadId){
        while (true){
            lock.lock();
            try{
                if(count>10) break;

                if(threadId!=threadTurn){
                    try{
                        condition.await();
                    }catch (InterruptedException e){
                       Thread.currentThread().interrupt();
                       return;
                    }
                }else{
                    System.out.println("Thread-" + threadId + ": 2 x " + count + " = " + (2 * count));
                    count++;
                    threadTurn = (threadTurn % 5) + 1; // next thread
                    condition.signalAll(); // wake up all waiting threads

                }
            }finally {
                lock.unlock();
            }
        }
    }

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newFixedThreadPool(5);
        TablePrinterWithLock printer = new TablePrinterWithLock();

        for (int i=1;i<=5;i++){
            final int threadId = i;
            executorService.submit(()->printer.print(threadId));
        }

        executorService.shutdown();
    }





}
