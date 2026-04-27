package CodingQuestions.Strings.Easy;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatingCharacter {


    public static void findFirstRepeatingCharacterV1(String s) {

        Map<Character, Long> map = s.chars().mapToObj(i -> (char) i).collect(
                Collectors.groupingBy(
                        Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(map);
        map.entrySet().stream().filter(e -> e.getValue() > 1).map(Map.Entry::getKey).findFirst().ifPresent(System.out::println);

    }

    public static void findFirstRepeatingCharacterV2(String s) {
        Set<Character> seen = new LinkedHashSet<>();

        for (char c : s.toCharArray()) {
            if (!seen.add(c)) {
                System.out.println("First repeating character: " + c);
                return;
            }
        }

        System.out.println("No repeating characters found");
    }

    public static void findFirstRepeatingCharacterV3(String s) {
        Set<Character> seen = new HashSet<>();

        s.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> !seen.add(c)) // `add` returns false if character is already seen
                .findFirst()
                .ifPresentOrElse(
                        c -> System.out.println("First repeating character: " + c),
                        () -> System.out.println("No repeating characters found")
                );
    }


    public static void main(String[] args) {
        String s = "abcdeefbbsbs";
        findFirstRepeatingCharacterV1(s);       // b
        findFirstRepeatingCharacterV2("ABCADE");   // Output: A
        findFirstRepeatingCharacterV3("XYZ");      // Output: No repeating characters found
    }
}
