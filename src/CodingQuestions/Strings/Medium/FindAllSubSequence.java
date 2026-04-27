package CodingQuestions.Strings.Medium;

import java.util.ArrayList;
import java.util.List;

public class FindAllSubSequence {


    public static void generateSubsequences(String s, int index, StringBuilder sb, List<String> result) {

        generateSubsequences(s, index+1, sb, result);
    }

    public static void main(String[] args) {

        String s = "abc";
        StringBuilder sb = new StringBuilder();
        List<String> result = new ArrayList<>();
        generateSubsequences(s, 0, sb,result);

    }


}
