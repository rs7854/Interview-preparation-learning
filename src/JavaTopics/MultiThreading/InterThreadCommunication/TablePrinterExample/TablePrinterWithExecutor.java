package JavaTopics.MultiThreading.InterThreadCommunication.TablePrinterExample;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TablePrinterWithExecutor {

    private int count = 1; // 2 x count = ?
    private int threadTurn = 1; // Whose turn (1-5)

    public synchronized int getCount() {
        return count;
    }

    public synchronized void print(int threadId){
        while(count<=10){
            if(threadId!=threadTurn){
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }else{
                // Correct thread — print and move forward
                System.out.println("Thread-" + threadId + ": 2 x " + count + " = " + (2 * count));
                count++;

                // Decide next thread in round-robin
                threadTurn = (threadTurn % 5) + 1;

                notifyAll(); // Wake up all waiting threads
            }
        }
    }

    public static void main(String[] args) {

        TablePrinterWithExecutor printer = new TablePrinterWithExecutor();

        ExecutorService executorService = Executors.newFixedThreadPool(5);

        for(int i=1;i<=5;i++){
            final int threadId = i;
            executorService.submit(()->{
                while (true){
                    synchronized (printer){
                        if(printer.getCount()>10) break;
                    }
                    printer.print(threadId);
                }
            });
        }

        executorService.shutdown();
    }
}
