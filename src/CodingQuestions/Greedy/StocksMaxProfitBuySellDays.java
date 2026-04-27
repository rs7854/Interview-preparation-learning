package CodingQuestions.Greedy;

import static CodingQuestions.Greedy.StocksMaxProfit.maxProfitOptimized;

public class StocksMaxProfitBuySellDays {

    //one pair Buy/Sell day T->O(n) S->O(1)
    static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        int buyDay = 0;     // day to buy (index)
        int sellDay = 0;    // day to sell (index)
        int tempBuyDay = 0; // track potential buy day when new min price found

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                tempBuyDay = i; // new potential buy day
            } else if (prices[i] - minPrice > maxProfit) {
                maxProfit = prices[i] - minPrice;
                buyDay = tempBuyDay; // confirm the buy day
                sellDay = i;         // current day is the best selling day
            }
        }

        System.out.println("Buy on day: " + buyDay + " (Price: " + prices[buyDay] + ")");
        System.out.println("Sell on day: " + sellDay + " (Price: " + prices[sellDay] + ")");
        System.out.println("Max Profit: " + maxProfit);

        return maxProfit;
    }

    //all possible pairs T->O(n²) S->O(n)
    static void findAllMaxProfitPairs(int[] prices) {

//        List<int[]> result = new ArrayList<>();

        // Step 1: Find max profit
        int maxProfit = maxProfitOptimized(prices);

        System.out.println("Max Profit = " + maxProfit);
        System.out.println("Buy/Sell pairs that yield max profit:");

        // Step 2: Find all pairs that yield that max profit
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                if (prices[j] - prices[i] == maxProfit) {
                    System.out.println("Buy on day " + i + " (₹" + prices[i] + "), Sell on day " + j + " (₹" + prices[j] + ")");
//                    result.add(new int[]{i, j}); // store [buyDay, sellDay]
                }
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {5, 4, 6, 10, 2, 8, 5};
        findAllMaxProfitPairs(arr);
    }
}
