package CodingQuestions.Strings.Easy;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CheckAnagram {

    static boolean checkAnagramV1(String a, String b) {
        if (a.length() != b.length()) return false;

        int[] count = new int[26]; // assuming lowercase a-z

        for (int i = 0; i < a.length(); i++) {
            count[a.charAt(i) - 'a']++;
            count[b.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) return false;
        }

        return true;
    }

    public static boolean checkAnagramV2(String s1, String s2) {

        char[] c1 = s1.toCharArray();
        Arrays.sort(c1);
        char[] c2 = s2.toCharArray();
        Arrays.sort(c2);


        return Arrays.equals(c1, c2);

    }

    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";
        System.out.println(checkAnagramUnicode(s1,s2));

//        checkAnagramUnicode("123abc", "bca321");// → ✅ true
//        System.out.println(checkAnagramUnicode("Dormitory", "dirty room"));// → ❌ false (space not ignored)
//        System.out.println(checkAnagramUnicode("ñandú", "dúañn"));//   → ✅ true
//        System.out.println("V1 " + checkAnagramV1(s1, s2));
//        System.out.println("V2 " + checkAnagramV2(s1, s2));


    }

    public static boolean checkAnagramUnicode(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        Map<Character, Integer> freqMap = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);

            freqMap.put(c1, freqMap.getOrDefault(c1, 0) + 1);
            freqMap.put(c2, freqMap.getOrDefault(c2, 0) - 1);
        }

        // Check all values are 0
        for (int count : freqMap.values()) {
            if (count != 0) return false;
        }

        return true;
    }
}
