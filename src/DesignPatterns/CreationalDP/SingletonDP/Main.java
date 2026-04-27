package DesignPatterns.CreationalDP.SingletonDP;

public class Main {


    public static void main(String[] args) {

        SingletonDP obj1 = SingletonDP.getInstance4();
        SingletonDP obj2 = SingletonDP.getInstance4();
        SingletonDP obj3 = SingletonDP.getInstance4();
        System.out.println(obj1==obj2);
        System.out.println("obj2: "+obj2.hashCode());
        System.out.println("obj3: "+obj3.hashCode());


        //ENUM CHECKS
//        Singleton inst1 = Singleton.INSTANCE;
//        Singleton inst2 = Singleton.INSTANCE;
//
//        System.out.println("inst1:" + inst1.hashCode());
//        System.out.println("inst2:" + inst2.hashCode());



    }
}
