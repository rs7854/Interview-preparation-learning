package JavaTopics.MultiThreading.InterThreadCommunication.TablePrinterExample;

public class TablePrinterBasic {

    private int count = 1;          // Current multiplier (1 to 10)
    private int threadTurn = 1;     // Which thread's turn: 1, 2, or 3

    public synchronized void print(int threadId){

        while (count<10){
            if(threadId!=threadTurn){
                try{
                    wait();
                } catch (InterruptedException e) {
                   e.printStackTrace();
                }
            }else{
                System.out.println("Thread-" + threadId + ": 2 x " + count + " = " + (2 * count));
                count++;

                // Decide next thread's turn in round-robin
                threadTurn = (threadTurn % 3) + 1;
                notifyAll();
            }
        }

    }

    public static void main(String[] args) {

        TablePrinterBasic t = new TablePrinterBasic();

        Runnable task1 = () -> {
            while(true) t.print(1);
        };

        Runnable task2 = () -> {
            while(true) t.print(3);
        };

        Runnable task3 = () -> {
            while(true) t.print(2);
        };

        new Thread(task1).start();
        new Thread(task2).start();
        new Thread(task3).start();
    }
}
