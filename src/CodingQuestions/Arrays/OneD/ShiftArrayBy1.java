package CodingQuestions.Arrays.OneD;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ShiftArrayBy1 {

    static int[] insertZeroAfterOne(int[] arr) {
        List<Integer> result = new ArrayList<>();

        for (int value : arr) {
            result.add(value);
            if (value == 1) {
                result.add(0);
            }
        }

        // Convert back to array
        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    static void shiftArrayBy1(int[] arr) {

        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                int j=arr.length-1;
                while(j>i){
                    arr[j]=arr[j-1];
                    j--;
                }
                arr[i+1]=0;
            }
        }


    }

    public static void main(String[] args) {
        int[] arr3 = new int[]{1,2,5,1,6,3,2};//[1,0,2,5,1,0,6]
        shiftArrayBy1(arr3);
        System.out.println(Arrays.toString(arr3));
    }

    static void insertZeroAfterOneFixedSize(int[] arr) {
        int n = arr.length;

        // Step 1: Count how many 1s we can actually process
        int count1 = 0;
        for (int i = 0; i + count1 < n; i++) {
            if (arr[i] == 1) {
                if (i + count1 + 1 < n) {
                    count1++;
                } else {
                    break;
                }
            }
        }

        // Step 2: Process from end using two pointers
        int i = n - 1 - count1;  // original element pointer
        int j = n - 1;              // write pointer

        while (i >= 0) {
            if (arr[i] == 1) {
                arr[j--] = 0;
                arr[j--] = 1;
            } else {
                arr[j--] = arr[i];
            }
            i--;
        }
    }


}
