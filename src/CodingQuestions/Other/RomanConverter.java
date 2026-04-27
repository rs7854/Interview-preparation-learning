package CodingQuestions.Other;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class RomanConverter {


    public String convert(int num){

        StringBuilder ans = new StringBuilder();
        Map<Integer,String> map = new LinkedHashMap<>();
        map.put(10, "X");
        map.put(9, "IX");
        map.put(5, "V");
        map.put(4, "IV");
        map.put(1, "I");

        for(int key : map.keySet()){
            String value = map.get(key);

            while(num>=key){
                ans.append(value);
                num-=key;
            }
        }

        return ans.toString();

    }

    // Converts Roman numeral to Integer
    public int romanToInt(String s) {

        //I ,II ,III, IV ,V,VI,VII , VIII ,IX ,X

        Map<Character,Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 5000);

        int total =0;
        int prev =0;

        for(int i=s.length()-1;i>=0;i--){

            int curr = map.get(s.charAt(i));
            if(curr < prev){
                total -= curr;
            }else{
                total += curr;
            }
        }

        return total;
    }

    // Converts Integer to Roman numeral
    public String intToRoman(int num) {

        if (num <= 0 || num > 3999) {
            throw new IllegalArgumentException("num must be in range 1..3999");
        }

        String[] romans = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        int[] values = {1000,900,500,400,100,90,50,40,10,9,5,4,1};

        StringBuilder sb = new StringBuilder();
        for(int i=0;i<values.length;i++){
            while(num>=values[i]){
                    num -= values[i];
                    sb.append(romans[i]);
            }
            if(num==0) break;
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        RomanConverter converter = new RomanConverter();

        // Example usage:
        String roman = "XIV";
        int number = converter.romanToInt(roman);
        System.out.println("Roman to Integer: " + roman + " -> " + number);

        int intValue = 29;
        String romanValue = converter.intToRoman(intValue);
        System.out.println("Integer to Roman: " + intValue + " -> " + romanValue);
    }
}
