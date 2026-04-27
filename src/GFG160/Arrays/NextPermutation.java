package GFG160.Arrays;

import java.util.Arrays;


public class NextPermutation {

    static void nextPermutation(int[] arr){

        int i = arr.length;
        int pivot = -1 ;
        while(i>=0 && arr[i-1] <= arr[i-2]){
            System.out.println(arr[i-1] + " <= " + arr[i-2] +" i:" +i);
            i--;
        }
        System.out.println("before:"+Arrays.toString(arr));
        i=i-2;
        if(i>0){
            pivot = arr[i];
            int j = arr.length-1;
            System.out.println("pivot:"+pivot);
            while(arr[j] <= pivot){
                System.out.println(arr[j] +" >= "+pivot);
                j--;
            }

            System.out.println("arr[n]:"+arr[j]);

            printSubArray(arr,i+1);
            System.out.println();

            swap(arr,i,j);
            System.out.println("after:"+Arrays.toString(arr));
        }
        reverse(arr,i+1, arr.length-1);
        System.out.println(Arrays.toString(arr));

    }

    private static void printSubArray(int[] arr ,int i){
        while(i < arr.length){
            System.out.print(arr[i]+",");
            i++;
        }
    }

    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }

    static void swap(int [] arr,int left,int right){
        int i = arr[left];
        arr[left] = arr[right];
        arr[right] = i;
    }

    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 6, 5, 4};
        nextPermutation(arr);

    }

}
