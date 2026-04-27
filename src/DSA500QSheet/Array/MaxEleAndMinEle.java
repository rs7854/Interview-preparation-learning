package DSA500QSheet.Array;

public class MaxEleAndMinEle {

    /**
     * ✅ Naive Linear Scan (Iterative)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    static int maxEle(int[] arr) {
        int maxEle = Integer.MIN_VALUE;
        for (int ele : arr) {
            maxEle = Math.max(maxEle, ele); // Constant time comparison
        }
        return maxEle;
    }

    /**
     * ✅ Naive Linear Scan (Iterative)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    static int minEle(int[] arr) {
        int minEle = Integer.MAX_VALUE;
        for (int ele : arr) {
            minEle = Math.min(minEle, ele); // Constant time comparison
        }
        return minEle;
    }


    /**
     * ✅ Recursive Max
     * Time Complexity: O(n)
     * Space Complexity: O(n) — due to recursive call stack
     */
    static int findMaxRecursive(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }
        int maxInRest = findMaxRecursive(arr, index + 1);
        return Math.max(arr[index], maxInRest);
    }

    /**
     * ✅ Recursive Min
     * Time Complexity: O(n)
     * Space Complexity: O(n) — due to recursive call stack
     */
    static int findMinRecursive(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }
        int minInRest = findMinRecursive(arr, index + 1);
        return Math.min(arr[index], minInRest);
    }

    public static void main(String[] args) {
        int[] arr = {1, 9, 3, 7, 5, 10};

        System.out.println("Naive Max: " + maxEle(arr));
        System.out.println("Naive Min: " + minEle(arr));

        int[] result = findMinMaxPairwise(arr);
        System.out.println("Pairwise Min: " + result[0]);
        System.out.println("Pairwise Max: " + result[1]);

        System.out.println("Recursive Max: " + findMaxRecursive(arr, 0));
        System.out.println("Recursive Min: " + findMinRecursive(arr, 0));
    }




    /**
     * ✅ Optimal method using Pairwise Comparison (Tournament Method)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * Comparisons: ~ (3n/2 - 2), better than naive 2n - 2
     */
    static int[] findMinMaxPairwise(int[] arr) {
        int n = arr.length;

        if (n == 0) return new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}; // Edge case: empty array
        if (n == 1) return new int[]{arr[0], arr[0]};

        int min, max;
        int i;

        // Initialize min and max
        if (n % 2 == 0) {
            if (arr[0] > arr[1]) {
                max = arr[0];
                min = arr[1];
            } else {
                max = arr[1];
                min = arr[0];
            }
            i = 2;
        } else {
            max = min = arr[0];
            i = 1;
        }

        // Compare in pairs
        while (i < n - 1) {
            int localMin, localMax;

            if (arr[i] > arr[i + 1]) {
                localMax = arr[i];
                localMin = arr[i + 1];
            } else {
                localMax = arr[i + 1];
                localMin = arr[i];
            }

            if (localMax > max) max = localMax;
            if (localMin < min) min = localMin;

            i += 2;
        }

        return new int[]{min, max};
    }

}
