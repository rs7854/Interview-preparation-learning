package JavaTopics.MultiThreading.Other.Exp1;

import java.util.concurrent.*;

public class CustomThreadPoolExample {

    public static void main(String[] args) {

        int corePoolSize = 10;
        int maxPoolSize = 15;
        long keepAliveTime = 30;
        int queueCapacity = 20;

        // Custom thread factory to name threads
        ThreadFactory customThreadFactory = new ThreadFactory() {
            private int count = 1;
            public Thread newThread(Runnable r) {
                return new Thread(r, "CustomPoolThread-" + count++);
            }
        };

        // Custom RejectedExecutionHandler
        RejectedExecutionHandler customHandler = new RejectedExecutionHandler() {
            @Override
            public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
                System.out.println("❌ Task rejected: " + r.toString());
            }
        };

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                corePoolSize,
                maxPoolSize,
                keepAliveTime,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(queueCapacity),
                customThreadFactory,
                customHandler
        );

        // Submit 100 tasks to simulate high load
        for (int i = 1; i <= 100; i++) {
            executor.submit(new UserRequestTask(i));
        }

        executor.shutdown();
    }


    }

