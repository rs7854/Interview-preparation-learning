package CodingQuestions.Arrays.OneD;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumAllVersion {


    private static int[] findTwoSumV1(int[] arr, int target) {
        int[] ans = new int[2];

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[] {i, j};
                }
            }
        }
        return null;
    }

    private static int[] findTwoSumV2(int[] arr, int target) {
        int[] ans = new int[2];
        Map<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            // Check if the complement already exists
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            // Put current element after the check to avoid using it with itself
            map.put(arr[i], i);
        }
        return null;
    }


    public static void main(String[] args) {

        int[] arr = {2,6,5,3,8}; //[0,3]
        int target = 5;

        System.out.println("V1 :" + Arrays.toString(findTwoSumV1(arr, target)));
        System.out.println("V2 :" + Arrays.toString(findTwoSumV2(arr, target)));



    }


}
