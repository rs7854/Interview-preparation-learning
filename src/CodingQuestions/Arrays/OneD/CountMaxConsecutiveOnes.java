package CodingQuestions.Arrays.OneD;

public class CountMaxConsecutiveOnes {

    static int count(int[] arr) {

        int count = 0;
        int maxCount = 0;
        for (int i = 0; i < arr.length; i++) {

            if (1 == arr[i]) {
                count++;
            } else {
                count = 0;
            }

            if (maxCount < count) {
                maxCount = count;
            }
        }

        return maxCount;
    }


    public static void main(String[] args) {

        int[][] testCases = {
                {1, 1, 1, 1},                  // 4
                {0, 0, 0},                     // 0
                {1, 0, 1, 0, 1},               // 1
                {1, 1, 0, 0, 0},               // 2
                {0, 0, 1, 1, 1},               // 3
                {0, 1, 1, 1, 0},               // 3
                {1},                           // 1
                {0},                           // 0
                {1, 1, 0, 1, 1, 1, 1, 0, 1},   // 4
                {1, 1, 0, 1, 1},               // 2
                {1, 0, 7, 3, 1, 1, 1, 9, 1},   // 3
                {}                             // 0
        };

        for (int i = 0; i < testCases.length; i++) {
            int result = count(testCases[i]);
            System.out.println("arr" + i + " -> " + result);
        }
    }


}
