package JavaTopics.MultiThreading.Deadlock;

public class DeadlockViaMethods {

    private static final Object lockX = new Object();
    private static final Object lockY = new Object();

    public void methodA() {
        synchronized (lockX) {
            System.out.println("methodA: locked X");
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            synchronized (lockY) {
                System.out.println("methodA: locked Y");
            }
        }
    }

    public void methodB() {
        synchronized (lockY) {
            System.out.println("methodB: locked Y");
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            synchronized (lockX) {
                System.out.println("methodB: locked X");
            }
        }
    }

    public static void main(String[] args) {
        DeadlockViaMethods obj = new DeadlockViaMethods();

        Thread t1 = new Thread(obj::methodA);
        Thread t2 = new Thread(obj::methodB);

        t1.start();
        t2.start();
    }
}
