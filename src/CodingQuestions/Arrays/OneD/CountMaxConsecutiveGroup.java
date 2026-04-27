package CodingQuestions.Arrays.OneD;

import java.util.Arrays;

public class CountMaxConsecutiveGroup {


    static int[] findLongestConsecutiveGroup(int[] arr) {

        if (arr == null || arr.length == 0) return new int[0];

        int maxCount = 1;
        int count = 1;
        int startIndex = 0;
        int endIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] + 1 == arr[i]) {
                count++;
            } else {
                count = 1; // reset count
            }

            if (count > maxCount) {
                maxCount = count;
                startIndex = i - count + 1; // Corrected index logic
                endIndex = startIndex + count;
            }
        }

        return Arrays.copyOfRange(arr, startIndex, endIndex);
    }


    public static void main(String[] args) {

        int[] arr = {9, 11, 15, 16, 1, 2, 3, 4, 7, 9, 20};

        int[] arr1 = {5, 6, 7, 8, 9};

        int[] ans = findLongestConsecutiveGroup(arr);

        System.out.println(Arrays.toString(ans));

    }


}
