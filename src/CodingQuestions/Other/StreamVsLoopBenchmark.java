package CodingQuestions.Other;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamVsLoopBenchmark {
    static String s = "aabbccddeeffgghhiijjkkllmmnnooppqqrrssttuuvvwwxxyyzz".repeat(10000000); // 520,000 chars

    public static void main(String[] args) {
        // Warm-up (important for JIT optimization)
        for (int i = 0; i < 5; i++) {
            countWithLoop();
            countWithStream();
        }

        // Measure loop
        long start = System.nanoTime();
        countWithLoop();
        long end = System.nanoTime();
        System.out.println("Loop time:   " + (end - start) / 1_000_000 + " ms");

        // Measure stream
        start = System.nanoTime();
        countWithStream();
        end = System.nanoTime();
        System.out.println("Stream time: " + (end - start) / 1_000_000 + " ms");
    }

    static Map<Character, Long> countWithLoop() {
        Map<Character, Long> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0L) + 1);
        }
        return map;
    }

    static Map<Character, Long> countWithStream() {
        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));
    }
}
