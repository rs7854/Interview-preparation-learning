package CodingQuestions.Strings.Easy;

import java.util.*;

public class GroupAnagrams {

    private static List<List<String>> groupAnagrams(String[] input) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : input) {
            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String sortedKey = new String(ch);

            map.computeIfAbsent(sortedKey, k -> new ArrayList<>()).add(s); // Add original string
        }

        return new ArrayList<>(map.values());
    }


    public static void main(String[] args) {

        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(input));
        System.out.println(groupAnagramSizes(input));

    }

    private static Map<String,Integer> groupAnagramSizes(String[] input) {
        Map<String, Integer> countMap = new HashMap<>();

        for (String s : input) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            countMap.put(key, countMap.getOrDefault(key, 0) + 1); // just count
        }

        return countMap;
    }



}
