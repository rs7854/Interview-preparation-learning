package DSA500QSheet.Array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class KthMaxAndMinEle {

    static int KthMinWithSorting(int[] arr, int k) {
        Arrays.sort(arr); // ascending
        return arr[k - 1]; // kth min = kth smallest
    }

    static int KthMaxWithSorting(int[] arr, int k) {
        Arrays.sort(arr); // ascending
        return arr[arr.length - k]; // kth max = (length - k)th index
    }


    public static void main(String[] args) {

        int[] arr = {5,3,4,7,8,2,1,6};
        System.out.println(KthMaxWithSorting(arr, 5));
        System.out.println(KthMinWithSorting(arr, 5));

    }
}
