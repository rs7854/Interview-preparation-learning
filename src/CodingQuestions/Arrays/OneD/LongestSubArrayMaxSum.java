package CodingQuestions.Arrays.OneD;

public class LongestSubArrayMaxSum {
//    int [] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4}; //6

    static int maxSumSubArrayV1(int[] arr) {
        int maxSum = arr[0];             // Initialize with first element to handle all-negative arrays
        int curSum = arr[0];             // Start with the first element

        for (int i = 1; i < arr.length; i++) {
            int ele = arr[i];

            // Either extend the current subarray or start a new subarray from current element
            curSum = Math.max(ele, curSum + ele);

            // Update global max if needed
            maxSum = Math.max(maxSum, curSum);
        }

        return maxSum;
    }

    static int maxSumSubArrayV2(int[] arr) {
        int curSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int ele = arr[i];

            // If extending the previous subarray gives a better result
            if (curSum + ele > ele) {
                curSum = curSum + ele;
            } else {
                // Otherwise, start a new subarray from current element
                curSum = ele;
            }

            // Update maxSum if current sum is greater
            if (curSum > maxSum) {
                maxSum = curSum;
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int [] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4}; //6

        System.out.println(maxSumSubArrayV1(arr));

    }
}
