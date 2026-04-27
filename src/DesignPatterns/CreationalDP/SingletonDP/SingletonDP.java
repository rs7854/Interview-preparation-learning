package DesignPatterns.CreationalDP.SingletonDP;


public class SingletonDP {

    private static boolean instanctanceCreated = false;


//  Common part

    private SingletonDP(){
        if(instanctanceCreated){
            throw new RuntimeException();
        }
        instanctanceCreated = true;
    }


//  Method 1 � Classic Implementation || LazyInitialization
//  Pros: Memory is saved until the instance is actually needed.
//  Cons: If not thread-safe, it can lead to issues in a multi-threaded environment.
private static SingletonDP inst1 ;
    public static SingletonDP getInstance1() {
        if(inst1==null) {
            inst1 = new SingletonDP();
        }
        return inst1;
    }

//  Method 2 || Make getInstance() synchronized to Thread Safe
//  Pros: Ensures thread safety.
//  Cons: Synchronizing the method can have performance overhead.
private static SingletonDP inst2;
    public synchronized static SingletonDP getInstance2(){
        if(inst2==null){
            inst2 = new SingletonDP();
        }
        return inst2;
    }

//  Method 3 � Eager Instantiation
//  Pros: Thread-safe without synchronization.
//  Cons: Higher memory usage since the instance is created even if not used.
    private static SingletonDP inst3 = new SingletonDP();
    public static SingletonDP getInstance3() {
        return inst3;
    }


//  Method 4 � Most Efficient || Use �Double Checked Locking�
//  Pros: Efficient in terms of performance while ensuring thread safety.
//  Cons: Slightly more complex than the simple synchronized version.
    private volatile static SingletonDP inst4;
    public static SingletonDP getInstance4() {
        // Single Checked
        if(inst4==null) {
            synchronized (SingletonDP.class) {
                // Double checked
                if(inst4==null)
                    inst4 = new SingletonDP();
            }
        }
        return inst4;

    }

//    @Override
//    public int hashCode() {
//        return (int) new Random().nextInt(100);
//    }


}
