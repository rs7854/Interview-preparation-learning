package JavaTopics.MultiThreading.ExecutorFramework;

public class Main {

    private static  long factorial(int n){

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        long result = 1;
        for(int i=1;i<=n;i++){
            result *= i;
        }

        return result;
    }

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();
//        for(int i=0;i<10;i++) {
//            System.out.println(factorial(i));
//        }

        Thread[] t = new Thread[6];
        for (int i=1;i<10;i++){
            int finalI = i;
            t[i-1]  = new Thread(
                    ()->{
                        long result = factorial(finalI);
                        System.out.println(result);
                    }
            );
            t[i-1].start();
        }

        for(Thread t2 : t){
            try {
                t2.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        long endTime = System.currentTimeMillis();
        System.out.println("TotalTime:" + (endTime-startTime));
    }


}
