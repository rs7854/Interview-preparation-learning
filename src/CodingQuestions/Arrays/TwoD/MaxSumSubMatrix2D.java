package CodingQuestions.Arrays.TwoD;

public class MaxSumSubMatrix2D {


    private static int maxSumSubMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int maxSum = Integer.MIN_VALUE;

        for (int top=0;top<rows;top++){
            int[] temp = new int[cols];

            for(int bottom=top;bottom<rows;bottom++){
                for(int col=0;col<cols;col++){
                    temp[col] += matrix[bottom][col];
                }

                int kadaneSum = kadade(temp);
                maxSum = Math.max(maxSum, kadaneSum);
            }
        }

        return maxSum;
    }

    private static int kadade(int[] arr) {

        int maxSoFar = arr[0];
        int maxEndingHere = arr[0];

        for (int i = 1; i < arr.length; i++) {
            maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;
    }


    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, -1, -4, -20},
                {-8, -3, 4, 2, 1},
                {3, 8, 10, 1, 3},
                {-4, -1, 1, 7, -6}
        };

        System.out.println("Max Sum Submatrix: " + maxSumSubMatrix(matrix)); // Output: 29
    }


}
