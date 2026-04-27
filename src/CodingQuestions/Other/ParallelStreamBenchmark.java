package CodingQuestions.Other;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ParallelStreamBenchmark {
    static String s = "aabbccddeeffgghhiijjkkllmmnnooppqqrrssttuuvvwwxxyyzz".repeat(10000000); // ~520,000 characters

    public static void main(String[] args) {
        // Warm-up (to allow JIT optimization)
        for (int i = 0; i < 3; i++) {
            countWithStream();
            countWithParallelStream();
        }

        // 🔁 Stream benchmark
        long start = System.nanoTime();
        countWithStream();
        long end = System.nanoTime();
        System.out.println("Sequential stream: " + (end - start) / 1_000_000 + " ms");

        // 🔁 Parallel Stream benchmark
        start = System.nanoTime();
        countWithParallelStream();
        end = System.nanoTime();
        System.out.println("Parallel stream:   " + (end - start) / 1_000_000 + " ms");
    }

    static Map<Character, Long> countWithStream() {
        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));
    }

    static Map<Character, Long> countWithParallelStream() {
        return s.chars()
                .parallel()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));
    }
}
