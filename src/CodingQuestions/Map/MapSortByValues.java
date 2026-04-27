package CodingQuestions.Map;

import java.util.*;
import java.util.stream.Collectors;

public class MapSortByValues {

    public static Map<String, Integer> SortMapByValuesV2(Map<String, Integer> map) {

        // Step 1: Get entry list
        List<Map.Entry<String,Integer>> entryList = new ArrayList<>(map.entrySet());

        entryList.sort(Map.Entry.comparingByValue());

        Map<String,Integer> ans = new LinkedHashMap<>();

        for(Map.Entry<String,Integer> entry: entryList){
            ans.put(entry.getKey(), entry.getValue());
        }

        return ans;

    }

    public static Map<String, Integer> SortMapByValuesV1(Map<String, Integer> map) {
        return map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue()) // .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    public static void main(String[] args) {

        // Sample input
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Alice", 85);
        marks.put("Bob", 78);
        marks.put("Charlie", 92);
        marks.put("David", 88);

//        collect(Collectors.toMap(
//                keyMapper,       // how to get key from each stream item
//                valueMapper,     // how to get value
//                mergeFunction,   // what to do if two keys are the same
//                mapSupplier      // what type of Map to collect into
//        ));

        System.out.println("V2:"+SortMapByValuesV2(marks));
        System.out.println("V1:"+SortMapByValuesV1(marks));

    }


    public static Map<String, Integer> sortByValueV3(Map<String, Integer> map) {
        // Step 1: Convert map to list of entries
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());

        // Step 2: Manually sort using Bubble Sort (ascending by value)
        for (int i = 0; i < entryList.size() - 1; i++) {
            for (int j = 0; j < entryList.size() - i - 1; j++) {
                if (entryList.get(j).getValue() > entryList.get(j + 1).getValue()) { //if (entryList.get(j).getValue() < entryList.get(j + 1).getValue())
                    // Swap entries
                    Map.Entry<String, Integer> temp = entryList.get(j);
                    entryList.set(j, entryList.get(j + 1));
                    entryList.set(j + 1, temp);
                }
            }
        }

        // Step 3: Put sorted entries into LinkedHashMap
        Map<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : entryList) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        return sortedMap;
    }

}
