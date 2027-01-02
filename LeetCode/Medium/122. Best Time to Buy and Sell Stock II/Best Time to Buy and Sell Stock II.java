class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int buy = prices[0];

        for(int i = 1; i < prices.length; i++) {
            int cur = prices[i] - buy;

            if(cur > 0) {
                profit += cur;
            }
            buy = prices[i];
        }

        return profit;
    }
}