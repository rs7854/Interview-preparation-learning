package JavaTopics.MultiThreading.FutureAndCompletableFuture;

import java.util.concurrent.*;

public class CompletableFutureExample {
    public static void main(String[] args) throws Exception {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(1000); } catch (Exception e) {}
            return "Hello";
        });

        System.out.println("Doing something else...");

        String result = future.get(); // blocks
        System.out.println("Result: " + result);
    }
}
