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
// class Solution{
//     public int minCostClimbingStairs(int[] cost){
//         int n = cost.length;
//        int[] dp = new int[cost.length];
//         Arrays.fill(dp,-1);
//         return Math.min(sol(cost,dp,n-1),sol(cost,dp,n-2));
//     }
//     public int sol(int[] cost,int[] dp,int n){
//         if(n<0) return 0;
//         if(n==0 || n==1) return cost[n];
//         if(dp[n]!=-1) return dp[n];
//         int res = cost[n]+Math.min(sol(cost,dp,n-1),sol(cost,dp,n-2));
//         dp[n]=res;
//         return res;
//     }
// }
// Tabulatio method;
// class Solution{
//      public int minCostClimbingStairs(int[] cost){
//         int prev1 = 0;
//         int prev2 = 1;
//         for(int i =0;i<cost.length;i++){
//             int curr = cost[i]+Math.min(prev1,prev2);
//             prev2=prev1;
//             prev1=curr;
//         }
//         return Math.min(prev1,prev2);
//      }
// }
// Tabulation sum
class Solution{
      public int minCostClimbingStairs(int[] cost){
        int n = cost.length;
        int[] dp = new int[cost.length+1];
        dp[0]=cost[0];
        dp[1]=cost[1];
        for(int i =2;i<cost.length;i++){
           dp[i] = cost[i]+Math.min(dp[i-1],dp[i-2]);
        }
        return Math.min(dp[n-1],dp[n-2]);
      }
      }
