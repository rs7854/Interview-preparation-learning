package CodingQuestions.Arrays.OneD;

import java.util.ArrayList;
import java.util.List;

public class AllSubArrays {

    static List<List<Integer>>  findAllSubArray(int[] arr){
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                List<Integer> subArr = new ArrayList<>();

                for (int k = i; k <= j; k++) {
                    subArr.add(arr[k]);
                }

                ans.add(subArr);
            }
        }
        return  ans;
    }


    public static void main(String[] args) {

        int[] arr = {4,5,7,9};
        System.out.println(findAllSubArray(arr));


    }
}
