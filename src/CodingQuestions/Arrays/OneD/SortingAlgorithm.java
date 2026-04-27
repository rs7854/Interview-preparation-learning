package CodingQuestions.Arrays.OneD;

import java.util.Arrays;

public class SortingAlgorithm {

    static void sortingByBubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            // Inner loop compares adjacent elements
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    swap(arr, j, j+1);
                }
            }
        }

    }

    //find minimum value in array and put in first place
    static void sortingBySelectionSort(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            int minIndex = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minIndex]){
                    minIndex = j;
                }
            }
            swap(arr,i,minIndex);
        }

    }


    public static void main(String[] args) {

        int[] arr = getArray();

        System.out.println("Before sorting:" + Arrays.toString(arr));
        sortingByBubbleSort(arr);
        System.out.println("sorting by bubbleSort:" + Arrays.toString(arr));


        arr = getArray();
        sortingBySelectionSort(arr);
        System.out.println("sorting by selectionSort:" + Arrays.toString(arr));

    }

    static void swap(int[] arr, int x, int y) {
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }


    static int[] getArray(){
        return new int[]{5,4,3,2,1};
    }
}
