package JavaTopics.MultiThreading.Other.Exp1;

public class UserRequestTask implements Runnable{

    private final int taskId;

    public UserRequestTask(int taskId) {
        this.taskId = taskId;
    }


    @Override
    public void run() {
        System.out.println("Task " + taskId + " started by " + Thread.currentThread().getName());
        try {
            Thread.sleep(1000); // Simulate processing
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Task " + taskId + " finished by " + Thread.currentThread().getName());
    }
}
