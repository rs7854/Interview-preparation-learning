package CodingQuestions.Strings.Easy;

public class CheckPalindrome {

    static boolean isPalindrome(String s){

        for(int i=0;i<s.length()/2;i++){
            if(s.charAt(i)!=s.charAt(s.length()-i-1)){
                return  false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        String s= "123321";
        String s1 = "Rishabh";
        System.out.println(isPalindrome(s1));
    }
}
