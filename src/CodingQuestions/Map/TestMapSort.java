package CodingQuestions.Map;

import java.util.HashMap;
import java.util.Map;

public class TestMapSort {

    public static void main(String[] args) {
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Alice", 85);
        marks.put("Bob", 78);
        marks.put("Charlie", 92);
        marks.put("David", 88);

        System.out.println("Original: " + marks);

        // Stream sort ascending
        System.out.println("Stream ASC: " + MapSortHelper.sortByValueWithStream(marks, false));

        // Stream sort descending
        System.out.println("Stream DESC: " + MapSortHelper.sortByValueWithStream(marks, true));

        // Collections.sort ascending
        System.out.println("Collections ASC: " + MapSortHelper.sortByValueWithCollections(marks, false));

        // Collections.sort descending
        System.out.println("Collections DESC: " + MapSortHelper.sortByValueWithCollections(marks, true));

        // Manual bubble sort ascending
        System.out.println("Manual ASC: " + MapSortHelper.sortByValueManually(marks, false));

        // Manual bubble sort descending
        System.out.println("Manual DESC: " + MapSortHelper.sortByValueManually(marks, true));
    }
}
