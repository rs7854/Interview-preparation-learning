package GFG160.Strings;

import java.util.Arrays;
import java.util.HashMap;

public class Anagrams {


//    Comparison Summary
//    Method	                Time Complexity	    Space Complexity
//    Sorting and Comparing	    O(n log n)	        O(n)
//    Character Count (Array)	O(n)	            O(1)
//    Character Count (HashMap)	O(n)	            O(n)
//    Java 8 Streams	        O(n log n)	        O(n)

    static boolean method1(String A ,String B){

        int[] count = new int[26];
//        System.out.println("start count" + Arrays.toString(count));

        for(int i=0;i<A.length();i++){
//            System.out.println("before Increment count" + Arrays.toString(count));
//            System.out.println("A.charAt(i)-'a':"+(A.charAt(i)-'a'));
//            System.out.println("A.charAt(i):"+(A.charAt(i)));
            count[A.charAt(i)-'a']++;
//            System.out.println("B.charAt(i)-'a':"+(B.charAt(i)-'a'));
//            System.out.println("After Increment count" + Arrays.toString(count));
            count[B.charAt(i)-'a']--;
//            System.out.println("after decrease count" + Arrays.toString(count));
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;

    }

    static boolean method2(String s1 ,String s2){

        // If the lengths are different, they can't be anagrams
        if (s1.length() != s2.length()) {
            return false;
        }

        // Create a frequency map for characters
        HashMap<Character, Integer> countMap = new HashMap<>();

        // Count characters in s1
        for (char c : s1.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }

        // Decrease the frequency based on characters in s2
        for (char c : s2.toCharArray()) {
            if (!countMap.containsKey(c)) {
                return false; // If any character in s2 doesn't exist in s1, it's not an anagram
            }
            countMap.put(c, countMap.get(c) - 1);
            if (countMap.get(c) < 0) {
                return false; // If frequency goes negative, they are not anagrams
            }
        }

        return true;

    }

    public static boolean Method3(String s1, String s2) {
        // If the lengths are different, they can't be anagrams
        if (s1.length() != s2.length()) {
            return false;
        }

        // Convert the strings to char arrays and sort them
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        // Sort the arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare the sorted arrays
        return Arrays.equals(arr1, arr2);
    }


    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        method1(s1,s2);
    }

}
