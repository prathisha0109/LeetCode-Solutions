import java.util.Arrays;

class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n + 1][amount + 1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }
        for (int j = 1; j <= amount; j++) {
            dp[0][j] = amount + 1; 
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= amount; j++) {
                int exclude = dp[i - 1][j];
                int include = amount + 1;
                if (j >= coins[i - 1]) {
                    include = 1 + dp[i][j - coins[i - 1]];
                }
                dp[i][j] = Math.min(exclude, include);
            }
        }
        return dp[n][amount] > amount ? -1 : dp[n][amount];
    }
}