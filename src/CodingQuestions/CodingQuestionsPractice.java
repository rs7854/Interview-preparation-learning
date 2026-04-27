package CodingQuestions;

import java.util.*;

/*
        1. Find duplicate element // using set (java 8 stream) , remove duplicate and add element only once
        2. Frequency of each character in String ,first nonRepeating character,
        3. SortMap by values (Both Ways)
        4. Check anagrams ,check palindrome
        5. Compress string , find LCP(longestCommonPrefix)
        6. Maximum subArray sum and subArray
        7. Valid parenthesis
        8. Two sum ,Three sum
        9. Stack and Queue Implementation
        10. find consecutive one's array and count,
        11. find consecutive group with increment and count
        13. BuySell Stocks MaxProfit
        14. sortArray , sortString , find factorial , print Fibonacci (both ways)
        15. shift arrays  {1,2,0,3,5,6} = {1,2,0,0,3,5}
        16. Linked list loop exist ,reverse (Both ways recursion,for-loop)
        17. check two number represents as a prime number
        18. roman number to integer and vice versa
 */


public class CodingQuestionsPractice {

    static List<Integer> integerListlist;
    static List<String> stringList;
    static String s;
    static String s1;
    static String s2;
    static String[] inputParen;
    static int target;

    static Map<String, Integer> map1;
    static Map<String, String> map2;
    static int[] arr;
    static int[] buyStocksSellInput;
    static int[] arr2;
    static int[] arr3;
    static String[] inputAnagram;


    public static void main(String[] args) {
        setup1();
        System.out.println(map1);
        System.out.println(map1);
    }




    static void setup1() {
        integerListlist = List.of(5, 2, 3, 2, 3, 7, 9, 56, 22, 5, 0);
        s = "geeksforgeeks";
        map1 = Map.of("Alice", 85, "Bob", 78, "Charlie", 92, "David", 88);
        stringList = List.of("geeksforgeeks", "geeks", "geek", "geezzer"); //gee
        s1 = "listen";
        s2 = "silent"; // true
        arr = new int[]{2, 1, -2, 4, 0, -1, 3, 1, -5, 3}; //maxSum=8 ,[2, 1, -2, 4, 0, -1, 3, 1], twoSum=[3,6] ,
        target = 7;
        inputParen = new String[]{"()", "()[]{}", "((({[}))", "([{}])"}; //true,true,false,true
        inputAnagram = new String[]{"eat", "tea", "tan", "ate", "nat", "bat"};

        buyStocksSellInput = new int[]{5, 4, 6, 10, 2, 8, 5}; // maxProfit = 6
        arr2 = new int[]{1, 1, 2, 3, 4, 0, 1, 1, 1, 1, 0, 1}; //4 , [1,1,1,1] , [1,2,3,4];
        arr3 = new int[]{1, 2, 5, 1, 6, 3, 2};//[1,0,2,5,1,0,6]
    }


}
