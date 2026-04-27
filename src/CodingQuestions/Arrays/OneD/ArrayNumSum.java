package CodingQuestions.Arrays.OneD;

public class ArrayNumSum {


    public static int[] addTwoArrays(int[] A, int[] B) {

        return new int[]{}; // placeholder
    }

    public static void main(String[] args) {
        int[] A = {2, 4, 3}; // represents 342
        int[] B = {5, 6, 4}; // represents 465

        int[] result = addTwoArrays(A, B);

        System.out.print("Sum: ");
        for (int digit : result) {
            System.out.print(digit + " ");
        }
        System.out.println(); // Expected: 7 0 8
    }
}
