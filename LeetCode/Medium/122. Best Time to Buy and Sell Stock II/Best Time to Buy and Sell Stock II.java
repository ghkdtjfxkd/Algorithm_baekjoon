class Solution {
    public int maxProfit(int[] prices) {
        int sum = 0;
        int pre = prices[0];
        for(int i = 1; i < prices.length; i++) {
            if(pre < prices[i]) {
                sum += prices[i] - pre;
            }
            pre = prices[i];
        }
        return sum;
    }
}