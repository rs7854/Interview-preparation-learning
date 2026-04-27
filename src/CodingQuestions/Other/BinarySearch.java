package CodingQuestions.Other;

import java.util.Arrays;

public class BinarySearch {

    static int binarySearchInteger(int[] arr, int num){
        int start =0;
        int end = arr.length;
        while(start<=end){
            int mid = start + (end - start) / 2;
            if(arr[mid]==num){
                return mid;
            }else if(arr[mid]<num){
                start = mid+1;
            }else {
                end = mid-1;
            }

        }

        return -1;
    }

    static int binarySearchChar(String str, char target) {
        int start = 0;
        int end = str.length() - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            char midChar = str.charAt(mid);

            if (midChar == target) {
                return mid; // found at index mid
            } else if (midChar > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return -1; // not found
    }


    public static void main(String[] args) {
        int[] arr = {5,3,2,0,16,7,8};
        String sortedStr = "abcdefg";
        Arrays.sort(arr);
        System.out.println("index:" + binarySearchInteger(arr,7));
        System.out.println("index:" + binarySearchChar(sortedStr,'d'));

    }
}
