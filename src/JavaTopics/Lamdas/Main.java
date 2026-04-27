package JavaTopics.Lamdas;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {


    public static void main(String[] args) {
        Validater<User> checkNameStartWithA = u -> u.getName().startsWith("A");

        List<User> users = List.of(
                new User("Alice", 25),
                new User("Bob", 17),
                new User("Charlie", 30),
                new User("Diana", 15)
        );

       @SuppressWarnings("unchecked")
       List<User> ans = users.stream().filter((Predicate<? super User>) checkNameStartWithA).toList();


    }
}
