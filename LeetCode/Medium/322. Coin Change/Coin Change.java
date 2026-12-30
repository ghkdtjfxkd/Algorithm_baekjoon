import java.util.*; 

class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount == 0) return 0;

        int[] dp = new int[amount + 1];
        int min = Integer.MAX_VALUE;

        for(int c : coins) {
            if(c > amount) continue;
            dp[c] = 1;
            min = Math.min(min, c);
        }

        if(amount < min) return -1;

        for(int i = min; i <= amount; i++) {
            if(dp[i] == 0) continue;
            for(int coin : coins) {
                if(coin > amount || i + coin > amount) continue;

                int nxt = i + coin;
                if(dp[nxt] == 0) {
                    dp[nxt] = dp[i] + 1;
                } else {
                    dp[nxt] = Math.min(dp[i] + dp[coin], dp[nxt]);
                }
                
                
            }
        }

        return dp[amount] == 0 ? -1 : dp[amount];
    }
}