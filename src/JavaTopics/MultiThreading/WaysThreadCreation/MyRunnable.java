package JavaTopics.MultiThreading.WaysThreadCreation;

import java.time.LocalTime;

public class MyRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println("Implements Runnable: " + Thread.currentThread().getName() + " | Time: " + LocalTime.now());
    }
}
