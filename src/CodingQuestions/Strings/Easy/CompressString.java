package CodingQuestions.Strings.Easy;

public class CompressString {

    private static String compressString(String str) {

        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int countConsecutive = 1;

        for(int i = 1;i<str.length();i++){
            if(str.charAt(i) == str.charAt(i-1)){
                countConsecutive++;
            }else{
                sb.append(str.charAt(i-1));
                sb.append(countConsecutive);
                countConsecutive = 1;
            }
        }

        // Append the last character and its count
        sb.append(str.charAt(str.length()-1));
        sb.append(countConsecutive);

        return sb.length() < str.length() ? sb.toString() : str;
    }


    public static void main(String[] args) {
        System.out.println(compressString("AABBBCCDDDDAAEQQLAA"));
        System.out.println(compressString("aabcccccaaa"));
    }


}



