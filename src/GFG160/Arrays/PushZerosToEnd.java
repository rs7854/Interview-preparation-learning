package GFG160.Arrays;

import java.util.Arrays;

public class PushZerosToEnd {

    static void  pushZerosToEnd1(int[] arr) {
        int right = 0;
        for(int left=0;left<arr.length;left++){
            System.out.println("left:"+ left + " arr[left]:"+arr[left]+" right:"+right);
            if(arr[left]!=0){
                System.out.println("before swap:"+Arrays.toString(arr));
                swap(arr,left,right);
                System.out.println("after swap:"+Arrays.toString(arr));
                right++;
            }

        }
    }

    static void  pushZerosToEnd(int[] arr) {

        int right=arr.length-1;
//        System.out.println(arr.length);
//        if(arr.length<=2){
//            if(arr[0]!=0){
//                swap(arr,0,1);
//            }
//            return;
//        }

        for(int left=0;left<arr.length;left++){
            System.out.println("left:"+ left + " arr[lrft]:"+arr[left]);
            if(arr[left]==0){
                System.out.println(Arrays.toString(arr));
                System.out.println(" left:"+left+" right:"+right);
                for(int i=left;i<right;i++){
                    System.out.println("before swap:"+Arrays.toString(arr));
                   swap(arr,i,i+1);
                    System.out.println("after swap:"+Arrays.toString(arr));
                }
               right--;

            }
            if(arr[left]==0)left--;
            if(left==right) break;
        }

        if(arr[0]==0){
            for(int i=0;i<arr.length-1;i++){
                swap(arr,i,i+1);
            }
        }

    }

    static void swap(int[] arr, int right,int left) {
        System.out.println("inside swap=============");
        System.out.println("right:"+right+ " left:"+left +" arr[right]:" +arr[right]+" arr[left]:"+arr[left]);
//        if(arr[right]!=0 && arr[left]!=0) return;
        int i = arr[left];
        arr[left] = arr[right];
        arr[right] = i;
    }
    public static int parseIntOrDefault(String str, int defaultValue) {
        if (str == null || str.isEmpty()) {
            return defaultValue;
        }
        return Integer.parseInt(str);
    }
    public static void main(String[] args) {

        int arr[] = { 1, 2, 0, 4, 3, 0, 5, 0};
        int arr5[] = {3,5,0,0,4};
        int arr1[] = {0, 0, 0 ,0 ,0, 0};
        int arr2[] = {0 ,0, 0, 3, 1, 4};
        int arr4[] = {0,0};
//        pushZerosToEnd(arr);
        pushZerosToEnd1(arr);
        System.out.println("ans:"+Arrays.toString(arr));








    }
}
