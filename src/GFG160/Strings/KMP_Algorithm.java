package GFG160.Strings;

import java.util.ArrayList;
import java.util.List;

public class KMP_Algorithm {

    static int[] computeLPSArray(String pattern){

        int m = pattern.length();
        int [] LPS = new int[m];
        int i=0;

        for(int j=1;j<m;) {
            char val1 = pattern.charAt(i);
            char val2 = pattern.charAt(j);

            if (val2 == val1) {
                i++;
                LPS[j] = i;
                j++;
            } else {
                if (i != 0) {
                    i = LPS[i - 1];
                } else {
                    LPS[j] = 0;
                    j++;
                }
            }

        }
        return LPS;
    }

    static List<Integer> findPattern(String text,String pattern){

        List<Integer> ans = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        int[] LPS = computeLPSArray(pattern);
        int i = 0,j = 0;

        while(i<n){

            if(text.charAt(i)==pattern.charAt(j)){
                i++;
                j++;
            }

            if(j==m){
                ans.add(i-j);
                j = LPS[j-1];
            }else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = LPS[j - 1];
                } else {
                    i++;
                }
            }
        }


        return  ans;

    }



    public static void main(String[] args) {

//        Input: txt = "abcab", pat = "ab"
//        Output: [0, 3]

        String txt = "abcab";
        String pat = "ab";

        System.out.println(findPattern(txt,pat));

    }

}
