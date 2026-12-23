// Memorixation method;
// class Solution {
//     public int climbStairs(int n) {
//         int[] dp = new int[n+1];
//         Arrays.fill(dp,-1);
//         return sol(n,dp);
//     }
//     public int sol(int n , int[] dp){
//         if(n<=2) return n;
//         if(dp[n]!=-1) return dp[n];
//         dp[n] = sol(n-1,dp)+sol(n-2,dp);
//         return dp[n];
//     }
// }
class Solution{
    public int climbStairs(int n){
        if(n<=2) return n;
        int[] dp = new int[n+1];
        dp[0]=0;
        dp[1]=1;
        dp[2]=2;
        for(int i=3;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
}