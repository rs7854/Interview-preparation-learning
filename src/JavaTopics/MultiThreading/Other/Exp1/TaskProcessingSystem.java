package JavaTopics.MultiThreading.Other.Exp1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskProcessingSystem {


    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        for(int i=1;i<=100;i++){
            UserRequestTask userRequestTask = new UserRequestTask(i);
            executorService.submit(userRequestTask);
        }

        executorService.shutdown(); // Don't accept new tasks; let existing ones finish
    }
}
