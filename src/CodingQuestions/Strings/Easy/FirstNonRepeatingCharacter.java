package CodingQuestions.Strings.Easy;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {

    static Character firstNonRChar(String s){

        Character ans = s.chars().mapToObj(c->(char) c ).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(x->x.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);

        return ans;
    }

    static Character findFirstNonRCharV2(String s){

        int[] freq = new int[26];

        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }

       for(char ch: s.toCharArray()){
           if(freq[ch-'a']==1) return ch;
        }

        return  null;

    }

    public static Character firstNonRepeatingCharV3(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null;
    }

    public static void main(String[] args) {

        String s = "aabdoepbbcdssoep";

        System.out.println("ans v1:"+firstNonRChar(s));
        System.out.println("ans V2:" +findFirstNonRCharV2(s));



    }
}
