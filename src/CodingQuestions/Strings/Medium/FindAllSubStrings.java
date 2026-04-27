package CodingQuestions.Strings.Medium;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindAllSubStrings {

    static List<String> findAllSubstringsV1(String s) {

        List<String> ans = new ArrayList<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                ans.add(s.substring(i, j + 1));
            }
        }


        return ans;
    }

    public static List<String> findAllSubstringsV2(String s) {
        List<String> ans = new ArrayList<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();//a
            for (int j = i; j < n; j++) {
                sb.append(s.charAt(j));
                ans.add(sb.toString());
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "abab";
        System.out.println("All:"+findAllSubstringsV1(s));
        System.out.println("Distinct:"+findAllSubstringsDistinct(s));

    }

    public static Set<String> findAllSubstringsDistinct(String s) {
        Set<String> ans = new HashSet<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();//a
            for (int j = i; j < n; j++) {
                sb.append(s.charAt(j));
                ans.add(sb.toString());
            }
        }
        return ans;
    }

    public static void generateSubstrings(String s, int start, int end, Set<String> result) {
        if (start == s.length()) {
            return;
        }

        if (end > s.length()) {
            // Move to next starting index
            generateSubstrings(s, start + 1, start + 1, result);
        } else {
            // Add current substring
            result.add(s.substring(start, end));

            // Extend current end index
            generateSubstrings(s, start, end + 1, result);
        }
    }
}
