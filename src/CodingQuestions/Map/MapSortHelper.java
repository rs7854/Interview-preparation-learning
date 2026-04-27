package CodingQuestions.Map;

import java.util.*;

public class MapSortHelper {

    // ✅ 1. Sort using Streams (Java 8+)
    public static Map<String, Integer> sortByValueWithStream(Map<String, Integer> map, boolean descending) {
        return map.entrySet()
                .stream()
                .sorted(descending
                        ? Map.Entry.<String, Integer>comparingByValue().reversed()
                        : Map.Entry.comparingByValue())
                .collect(
                        LinkedHashMap::new,
                        (m, e) -> m.put(e.getKey(), e.getValue()),
                        Map::putAll
                );
    }

    // ✅ 2. Sort using Collections.sort()
    public static Map<String, Integer> sortByValueWithCollections(Map<String, Integer> map, boolean descending) {
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());

        Collections.sort(entryList, new Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
                return descending
                        ? e2.getValue().compareTo(e1.getValue())
                        : e1.getValue().compareTo(e2.getValue());
            }
        });

        Map<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : entryList) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }

    // ✅ 3. Sort manually using Bubble Sort (no Collections or Streams)
    public static Map<String, Integer> sortByValueManually(Map<String, Integer> map, boolean descending) {
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());

        for (int i = 0; i < entryList.size() - 1; i++) {
            for (int j = 0; j < entryList.size() - i - 1; j++) {
                int left = entryList.get(j).getValue();
                int right = entryList.get(j + 1).getValue();

                boolean shouldSwap = descending ? left < right : left > right;
                if (shouldSwap) {
                    Map.Entry<String, Integer> temp = entryList.get(j);
                    entryList.set(j, entryList.get(j + 1));
                    entryList.set(j + 1, temp);
                }
            }
        }

        Map<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : entryList) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }
}
