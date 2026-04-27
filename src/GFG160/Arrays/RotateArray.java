package GFG160.Arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class RotateArray {


    static void reverse(int [] arr,int start,int end){
        while(start<end){
            int ele = arr[start];
            arr[start] = arr[end];
            arr[end] =ele;
            start++;
            end--;
        }
    }

    static void rotate1(int[] arr,int d){
        d = d % arr.length;
        reverse(arr,0,d-1);
        reverse(arr,d,arr.length-1);
        reverse(arr,0,arr.length-1);

    }


    static void rotate(int[] arr,int d){
        int[] ans = new int [arr.length];
        int c=0;
        for(int i=d;i<arr.length;i++){
            ans[c++] = arr[i];
        }
        System.out.println(Arrays.toString(ans));
        c = arr.length - d;
        System.out.println(c);
        for(int i=0;i<d;i++){
            ans[c++] = arr[i];
        }
        System.out.println(Arrays.toString(ans));
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
//        rotate(arr,2);
        rotate1(arr,12);
        System.out.println("ans:"+ Arrays.toString(arr));
    }
}
