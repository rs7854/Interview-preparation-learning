package DesignPatterns.CreationalDP.ObjectPoolDP.Exp2;

import java.util.ArrayList;
import java.util.List;

public class ObjectPool {

    private final List<ReusableObject> available = new ArrayList<>();
    private final List<ReusableObject> inUse = new ArrayList<>();
    private final int MAX_POOL_SIZE = 3; // Limit pool size

    public ReusableObject borrowObject(){
        if(available.isEmpty()){
            if(inUse.size() < MAX_POOL_SIZE){
                available.add(new ReusableObject());
            }else {
                throw new RuntimeException("No objects Available in pool");
            }
        }

        ReusableObject obj = available.remove(available.size()-1);
        inUse.add(obj);
        return  obj;
    }

    // Return object to pool
    public void returnObject(ReusableObject obj){
        inUse.remove(obj);
        available.add(obj);
    }




}
