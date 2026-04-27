package CodingQuestions.Strings.Easy;

public class SortString {


    // Bubble sort to sort string characters
    public static String sortString(String input) {
        char[] chars = input.toCharArray();
        int n = chars.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (chars[j] > chars[j + 1]) {
                    // swap characters
                    char temp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = temp;
                }
            }
        }

        return new String(chars);
    }

    public static void main(String[] args) {
        String unsorted = "dbca";

        String sorted = sortString(unsorted);
        System.out.println("Sorted string: " + sorted);  // Output: abcd
    }
}


