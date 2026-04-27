package JavaTopics.MultiThreading.WaysThreadCreation;

import java.time.LocalTime;

public class MyThread  extends Thread{
    public void run() {
        System.out.println("Extends Thread: " + Thread.currentThread().getName() + " | Time: " + LocalTime.now());
    }
}
