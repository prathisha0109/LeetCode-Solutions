// Recursion code
// class Solution {
//     public int sol(int n , int[] cost){
//         if(n==0 || n==1){
//             return 0;
//         }
//         return Math.min(sol(n-1,cost)+cost[n-1], sol(n-2,cost)+cost[n-2]);

//     }
//     public int minCostClimbingStairs(int[] cost) {
//         return sol(cost.length,cost);
//     }
// }
// Memorisation method(bottom up aproach)
class Solution{
    public int minCostClimbingStairs(int[] cost){
        int n = cost.length;
       int[] dp = new int[cost.length];
        Arrays.fill(dp,-1);
        return Math.min(sol(cost,dp,n-1),sol(cost,dp,n-2));
    }
    public int sol(int[] cost,int[] dp,int n){
        if(n<0) return 0;
        if(n==0 || n==1) return cost[n];
        if(dp[n]!=-1) return dp[n];
        int res = cost[n]+Math.min(sol(cost,dp,n-1),sol(cost,dp,n-2));
        dp[n]=res;
        return res;
    }
}