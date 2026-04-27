package CodingQuestions.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MapQuestions {


    @Override
    public boolean equals(Object obj) {
        return true;
    }

    @Override
    public int hashCode () {
        return 1;
    }

    public static void main(String[] args) {

        Map<Object,String> map = new HashMap<>();

        MapQuestions t1 = new MapQuestions();

        MapQuestions t2 = new MapQuestions();

        map.put(t1, "hi");

        map.put(t2, "hello");

        System.out.println(map.size());// what is the output of this

        System.out.println(map.get(t1)); // what is the output of this

        System.out.println(map.get(t2)); // what is the output of this


    }
}
