package JavaTopics.FunctionalInterface;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class BiConsumerExample implements BiConsumer<String, Integer> {
    @Override
    public void accept(String i1, Integer i2) {
        System.out.println("input-1: " + i1 + " input-2: " + i2);
    }


    public static void main(String[] args) {
        String i1 = "Rishabh";
        int i2 = 100;

        BiConsumerExample biConsumerExp1 = new BiConsumerExample();
        System.out.println("Traditional Approach");
        biConsumerExp1.accept(i1, i2);

//  ================================================================================================================================================================


        BiConsumer<String, Integer> biConsumerExp2 = new BiConsumer<String, Integer>() {
            @Override
            public void accept(String s, Integer integer) {
                System.out.println("input-1: " + i1 + " input-2: " + i2);
            }
        };

        System.out.println("Anonymous Approach");
        biConsumerExp2.accept(i1, i2);

//  ==========================================================================================================================================

        BiConsumer<String, Integer> biConsumerExp3 = (input1, input2) -> {
            System.out.println("input-1: " + input1 + " input-2: " + input2);
        };

        System.out.println("Lambda Approach");
        biConsumerExp3.accept(i1, i2);


//  ==========================================================================================================================================

        Map<String,Integer> map = new LinkedHashMap<>();
        map.put("santosh", 15000);
        map.put("ramesh", 20000);
        map.put("shyam", 25000);

        map.forEach(biConsumerExp3);
    }
}


