import java.util.*;

class Solution {
    int[] dp;
    Set<Integer> set = new HashSet<>();
    public int coinChange(int[] coins, int amount) {
        if(amount == 0) return 0;

        dp = new int[10001];
        Arrays.fill(dp, -1);

        for(int coin : coins) {
            if(coin <= amount){
                dp[coin] = 1;
            }
        }

        for(int i = 1; i <= amount; i++) {
            if(dp[i] == -1) continue;

            for(int coin : coins) {
                if(coin > amount - i) continue;
                int cur = i + coin;

                if(dp[cur] == -1) {
                    dp[cur] = dp[i] + 1;
                } else {
                    dp[cur] = Math.min(dp[i] + 1, dp[cur]);
                }
            }
        }

        return dp[amount];
    }

}