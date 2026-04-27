package DSA500QSheet.Array;

import java.util.Arrays;

public class ReverseArray {

    // ✅ Iterative in-place reversal
    // T = O(n), S = O(1)
    static void reverse(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n / 2; i++) {
            int lastEle = arr[n - 1 - i];
            arr[n - 1 - i] = arr[i];
            arr[i] = lastEle;
        }
    }

    // ✅ Tail-recursive in-place reversal
    // T = O(n), S = O(n) due to recursion call stack
    static void reverseInPlaceRecursively(int[] arr, int start) {
        int len = arr.length;

        // Base case: stop when past halfway
        if (start >= len / 2) return;

        // Swap start and end
        int temp = arr[start];
        arr[start] = arr[len - 1 - start];
        arr[len - 1 - start] = temp;

        // Recursive call to next index
        reverseInPlaceRecursively(arr, start + 1);
    }

    // ❌ Not in-place, recursive reverse into new array
    // T = O(n), S = O(n) (new array + call stack)
    static void reverseUsingRecursion(int[] ques, int[] ans, int i) {
        if (ques.length - i - 1 < 0) return;

        ans[i] = ques[ques.length - i - 1];
        reverseUsingRecursion(ques, ans, i + 1);
    }

    // ✅ In-place recursive reverse with start & end
    // T = O(n), S = O(n) due to call stack
    static void reverseRecursiveInPlace(int[] arr, int start, int end) {
        if (start >= end) return;

        // Swap start and end elements
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        // Move toward center
        reverseRecursiveInPlace(arr, start + 1, end - 1);
    }

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1, 0};
        int[] ans = new int[arr.length];

        System.out.println("Before: " + Arrays.toString(arr));

        // ✅ Uncomment the one you want to test:

        // Iterative in-place
        // reverse(arr);                         // T=O(n), S=O(1)

        // Recursive using extra array
        // reverseUsingRecursion(arr, ans, 0);   // T=O(n), S=O(n)
        // System.out.println("After: " + Arrays.toString(ans));

        // Tail-recursive in-place (using arr.length)
        // reverseInPlaceRecursively(arr, 0);    // T=O(n), S=O(n)

        // Recursive in-place using start & end
        reverseRecursiveInPlace(arr, 0, arr.length - 1);  // T=O(n), S=O(n)

        System.out.println("After: " + Arrays.toString(arr));
    }
}
