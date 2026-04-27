package CodingQuestions.Strings.Easy;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ValidParentheses {

    public static boolean isValidV1(String s) {

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            // Push opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                // Closing bracket — must match the top of the stack
                if (stack.isEmpty()) return false;

                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return stack.empty();

    }

    public static boolean isValidV2(String s) {

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                stack.push(')');
            } else if (ch == '{') {
                stack.push('}');
            } else if (ch == '[') {
                stack.push(']');
            } else {
                // ch is a closing bracket
                if (stack.isEmpty() || stack.pop() != ch) {
                    return false;
                }
            }
        }

        return stack.isEmpty();

    }

    static boolean isValidV3(String s){
        Map<Character, Character> bracketMap = new HashMap<>();
        bracketMap.put(')', '(');
        bracketMap.put('}', '{');
        bracketMap.put(']', '[');

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (bracketMap.containsValue(ch)) {
                stack.push(ch); // opening bracket
            } else if (bracketMap.containsKey(ch)) {
                if (stack.isEmpty() || stack.pop() != bracketMap.get(ch)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String input1 = "()";             // true
        String input2 = "()[]{}";         // true
        String input3 = "(]";             // false
        String input4 = "([{}])";         // true
        String input5 = "((({[}))";       // false

        System.out.println(isValidV1(input1));
        System.out.println(isValidV2(input2));
        System.out.println(isValidV2(input3));
        System.out.println(isValidV3(input4));
        System.out.println(isValidV3(input5));
    }


}
