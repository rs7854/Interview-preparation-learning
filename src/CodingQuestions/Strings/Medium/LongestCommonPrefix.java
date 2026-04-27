package CodingQuestions.Strings.Medium;

public class LongestCommonPrefix {


//    Worst case: O(N × M²)
//    N = number of strings
//    M = length of the shortest string
//   (Because substring + startsWith = O(M))
    public static String longestCommonPrefixBruteForce(String[] strs) {

        if (strs == null || strs.length == 0) return "";

        // 🔒 Use shortest string length to avoid out-of-bound issues
        String shortest = strs[0];
        for (String str : strs) {
            if (str.length() < shortest.length()) {
                shortest = str;
            }
        }

        // Start from the full shortest string and reduce
        for (int i = shortest.length(); i >= 0; i--) {
            String prefix = shortest.substring(0, i);
            boolean allMatch = true;

            for (int j = 0; j < strs.length; j++) {
                if (!strs[j].startsWith(prefix)) {
                    allMatch = false;
                    break;
                }
            }

            if (allMatch) return prefix;
        }

        return "";
    }

    public static String longestCommonPrefixVertical(String[] strs) {

        if(strs==null || strs.length==0) return "";

        String first = strs[0];
        for(int i=0;i<first.length();i++){

            char ch = first.charAt(i);
            for(int j=1;j<strs.length;j++){

                if(i >= strs[j].length() || strs[j].charAt(i) !=ch){
                    return strs[0].substring(0, i);
                }

            }
        }
        return strs[0];
    }

    public static String longestCommonPrefixVerticalV1(String[] strs){

        if(strs==null || strs.length<0) return "";

        for(int i=0;i<strs[0].length();i++){
            char ch = strs[0].charAt(i);
            for(int j=1;j<strs.length;j++){
                if(ch!= strs[j].charAt(i)){
                    return strs[0].substring(0,i);
                }
            }

        }

       return  strs[0];
    }








    public static void main(String[] args) {

        String[] input = {"geeksforgeeks", "geeks", "geek", "gezzer"};
        System.out.println(longestCommonPrefixBruteForce(input));
        System.out.println(longestCommonPrefixVertical(input));


    }


}