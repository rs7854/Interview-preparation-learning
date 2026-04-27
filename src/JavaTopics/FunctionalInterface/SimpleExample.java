package JavaTopics.FunctionalInterface;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

public class SimpleExample {

    public static void main(String[] args) {

        BiPredicate<Integer,Integer> bi = (x, y) -> {
            return (x%2==0) && (y%3==0);
        };
        BiFunction<Integer,Integer,String> biFunctionF = (x, y) -> {
            return "x:" + (x*2) + "y:" + (y*3);
        };

        BiConsumer<Integer,Integer> biConsumer = (x, y) -> {
            System.out.println(x+y);
        } ;

        Supplier<Integer> supplier = () -> Integer.parseInt("123");

        System.out.println(bi.test(2, 5));
        System.out.println(biFunctionF.apply(2, 3));
        biConsumer.accept(2, 5);
        supplier.get();
    }
}
