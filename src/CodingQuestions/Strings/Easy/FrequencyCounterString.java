package CodingQuestions.Strings.Easy;



public class FrequencyCounterString {

    /**
     * Method to count frequency of only lowercase letters (a-z)
     * Assumes input string contains only lowercase letters.
     *
     * Time Complexity: O(n) - where n is the length of the string
     * Space Complexity: O(1) - fixed 26-size array
     */
    static int[] freqCounterLowerCase(String s1) {
        int[] count = new int[26];

        for (char ch : s1.toCharArray()) {
            count[ch - 'a']++;
        }

        return count;
    }

    /**
     * Method to count frequency of all ASCII characters (supports symbols, digits, uppercase, etc.)
     *
     * Time Complexity: O(n) - where n is the length of the string
     * Space Complexity: O(1) - fixed 256-size array
     */
    static int[] freqCountAllASCIICharacter(String s) {
        int[] count = new int[256];

        for (char ch : s.toCharArray()) {
            count[ch]++;
        }

        return count;
    }

    public static void main(String[] args) {
        String s1 = "rubber";
        String s2 = "Rubb3r@2024!";

        // Lowercase only method test
        int[] lowerCaseFreq = freqCounterLowerCase(s1);
        System.out.println("Lowercase frequency count for '" + s1 + "':");
        print(lowerCaseFreq);

        System.out.println("\n-----------------------------\n");

        // All ASCII character method test
        int[] allCharFreq = freqCountAllASCIICharacter(s2);
        System.out.println("All ASCII character frequency count for '" + s2 + "':");
        print(allCharFreq);

    }

    static void print(int[] allCharFreq){

        for (int i = 0; i < allCharFreq.length; i++) {
            if (allCharFreq[i] > 0) {
                System.out.println((char) i + " = " + allCharFreq[i]);
            }
        }

    }
}
