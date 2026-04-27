package JavaTopics.HashMap;

import java.util.HashMap;
import java.util.Map;

public class Main {


    public static void main(String[] args) {

        Map map = new HashMap<>();

        Object a = new Object() { public int hashCode() { return 1; } };
        Object b = new Object() { public int hashCode() { return 1; } };
        map.put(a, "A");
        map.put(b, "B");

        System.out.println(map.size());
        System.out.println(map);
//        User P1 = new User("Alice");
//        User P2 = new User("Alice");
//
//        map.put(P1,"Developer");
//        map.put(P2,"Programmer");
//
//        System.out.println(map);
//        System.out.println(map.get(P1));
//        System.out.println(map.get(P2));


    }
}
