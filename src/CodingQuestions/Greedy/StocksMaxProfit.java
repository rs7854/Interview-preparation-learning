package CodingQuestions.Greedy;

public class StocksMaxProfit {

    //  T -> O(n²) S-> O(1)
    static int maxProfitBruteForce(int[] arr) {

        int maxProfit = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                int curProfit = arr[j] - arr[i];
                maxProfit = Math.max(maxProfit, curProfit);
            }

        }

        return maxProfit;

    }

    //T->O(n) S->O(1)
    static int maxProfitOptimized(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice;
            }
        }

        return maxProfit;
    }


    public static void main(String[] args) {

        int[] arr = {5, 4, 6, 10, 2, 8, 5};
        int[] arr1 = {9, 5, 6, 3};

        System.out.println("maxProfit Brute force:" + maxProfitBruteForce(arr));
        System.out.println("maxProfit optimized:" + maxProfitOptimized(arr));

    }


}
