package JavaTopics.FailFastAndSafeCollections.FailSafeCollection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {

    public static void main(String[] args) {

//        Map<String,Integer> concurrentHashMap = new ConcurrentHashMap<>();
        Map<String,Integer> concurrentHashMap = new HashMap<>();

        concurrentHashMap.put("A", 1);
        concurrentHashMap.put("B", 2);
        concurrentHashMap.put("C", 3);

        Iterator<Map.Entry<String, Integer>> iterator =  concurrentHashMap.entrySet().iterator();

        while (iterator.hasNext()){
            Map.Entry<String, Integer> entry = iterator.next();
            if(entry.getKey().equals("B")) iterator.remove();
            System.out.println(entry);

        }

        System.out.println(concurrentHashMap);


    }
}
