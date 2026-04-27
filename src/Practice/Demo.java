package Practice;



class Demo{

    public synchronized void show() {
        // synchronized on this (the object)
        System.out.println(Thread.currentThread().getName() + " acquired lock on " + this);
    }

    public static void main(String[] args) {
        Demo obj1 = new Demo();
        Demo obj2 = new Demo();

        Thread t1 = new Thread(() -> obj1.show()); // lock on obj1
        Thread t2 = new Thread(() -> obj2.show()); // lock on obj2


    }

}