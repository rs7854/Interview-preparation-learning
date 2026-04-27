package DesignPatterns.CreationalDP.ObjectPoolDP.Exp2;

public class Demo {

    public static void main(String[] args) {
        ObjectPool objectPool = new ObjectPool();

        ReusableObject object1 = objectPool.borrowObject();
        object1.dowork();

        ReusableObject object2 = objectPool.borrowObject();
        object2.dowork();

        ReusableObject object3 = objectPool.borrowObject();
        object3.dowork();

        // Return objects
        objectPool.returnObject(object1);
        objectPool.returnObject(object2);

        // Borrow again (reuse!)
        ReusableObject object4 = objectPool.borrowObject();
        object4.dowork();

        ReusableObject object5 = objectPool.borrowObject();
        object5.dowork();

    }
}
