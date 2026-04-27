package Practice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CodingQuestions {


    public static void main(String[] args) {

        String s = "aaabgdhagglkajlbc";

        Map<Character, Long> map = s.chars().mapToObj(i->(char) i).collect(Collectors.groupingBy(i->i, LinkedHashMap::new,Collectors.counting()));

        System.out.println(map);

        System.out.println(map.entrySet().stream().filter(i-> i.getValue()==1).findFirst());
    }

}
