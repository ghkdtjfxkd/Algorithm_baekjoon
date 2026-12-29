class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int sum = 0;

        for(int i = 1; i < prices.length; i++) {
            int cur = prices[i];

            if(cur > min) {
                sum = sum + cur - min;
                min = cur;
            } else {
                min = cur;
            }
        }
        return sum;
    }
}