package CodingQuestions.Arrays.OneD;

import java.util.Arrays;

public class LongestSubArrayMaximumSum {


    public static int[] maxSumSubArrayGroupV1(int[] nums) {
        int curSum = nums[0];
        int maxSum = nums[0];

        int startIndex = 0;          // Start index of current subarray
        int endIndex = 0;            // End index of max subarray
        int tempStart = 0;

        for (int i = 1; i < nums.length; i++) {

            int ele = nums[i];

            if (curSum + ele < ele) {
                curSum = ele;
                tempStart = i;
            } else {
                curSum += ele;
            }

            if (curSum > maxSum) {
                maxSum = curSum;
                startIndex = tempStart;
                endIndex = i;
            }
        }

        // Extract the subarray from startIndex to end
        return Arrays.copyOfRange(nums, startIndex, endIndex + 1);
    }

    static int[] maxSumSubArrayGroupV2(int[] arr) {

        int maxSum = Integer.MIN_VALUE;
        int curSum = 0;
        int count =0;
        int startIndex =0;
        int endIndex = 0;


        for(int i=0;i< arr.length;i++){
            int ele = arr[i];
            if(ele+curSum > ele){
                curSum +=ele;
                count++;
            }else {
                curSum = ele;
                count=1;
            }

            if (maxSum<curSum){
                maxSum=curSum;
                startIndex = i-count+1;
                endIndex = i+1;
            }


        }

        return Arrays.copyOfRange(arr, startIndex, endIndex);

    }

    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4}; //6

        System.out.println(Arrays.toString(maxSumSubArrayGroupV1(arr)));
        System.out.println(Arrays.toString(maxSumSubArrayGroupV2(arr)));
    }
}
