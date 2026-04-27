package JavaTopics.FunctionalInterface;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class BiFunctionExample implements BiFunction<List<Integer>, List<Integer>, List<Integer>> {

    @Override
    public List<Integer> apply(List<Integer> l1, List<Integer> l2) {
        return Stream.of(l1, l2).flatMap(List::stream).distinct().collect(Collectors.toList());
    }


    public static void main(String[] args) {

        List<Integer> l1 = List.of(1, 3, 1, 2, 2);
        List<Integer> l2 = List.of(5, 6, 7, 7, 5, 4);

        BiFunctionExample biFunctionExp1 = new BiFunctionExample();
        System.out.println("Traditional Approach:" + biFunctionExp1.apply(l1, l2));

//  ==========================================================================================================================================


        BiFunction<List<Integer>, List<Integer>, List<Integer>> biFunctionExp2 = new BiFunction<List<Integer>, List<Integer>, List<Integer>>() {

            @Override
            public List<Integer> apply(List<Integer> l1, List<Integer> l2) {
                return Stream.of(l1, l2).flatMap(List::stream).distinct().collect(Collectors.toList());
            }
        };

        System.out.println("Anonymous Approach:" + biFunctionExp2.apply(l1, l2));


//   ========================================================================================================================================================

        BiFunction<List<Integer>, List<Integer>, List<Integer>> biFunctionRemoveDuplicateExp3 = (list1, list2) -> {
            return Stream.of(list1, list2).flatMap(List::stream).distinct().collect(Collectors.toList());
        };

        Function<List<Integer>,List<Integer>> sortedFunction = (list1)->{
            return list1.stream().sorted().collect(Collectors.toList());
        };

        System.out.println("Lambda Approach:"+ biFunctionRemoveDuplicateExp3.andThen(sortedFunction).apply(l1, l2));

//   ========================================================================================================================================================

        Map<String,Integer> map = new LinkedHashMap<>();
        map.put("santosh", 15000);
        map.put("ramesh", 20000);
        map.put("shyam", 25000);


       BiFunction<String,Integer,Integer> incrementSalaryBy5000 = (key,value)->{
           return value+5000;
       };

       map.replaceAll(incrementSalaryBy5000);
       System.out.println(map);

    }
}
