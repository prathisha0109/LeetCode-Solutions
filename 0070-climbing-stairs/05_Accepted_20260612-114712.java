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
// Tabulation method;
// class Solution{
//     public int climbStairs(int n){
//         if(n<=2) return n;
//         int[] dp = new int[n+1];
//         dp[0]=0;
//         dp[1]=1;
//         dp[2]=2;
//         for(int i=3;i<=n;i++){
//             dp[i]=dp[i-1]+dp[i-2];
//         }
//         return dp[n];
//     }
// }
// /Space optimizatio method (Best solution)
class Solution{
    public int climbStairs(int n){
        if(n<=2) return n;
        int prev1=2;
        int prev2= 1;
        int prev3 = 0;
        for(int i =3;i<=n;i++){
            int curr = prev1+prev2;
            prev3 = prev2;
            prev2 = prev1;
            prev1= curr;
        }
        return prev1;
    }
}
// recursion
// class Solution{
//     public int climbStairs(int n){
//         if(n==0  || n==1) return 1;
//         return climbStairs(n-1)+climbStairs(n-2);
//     }
// } this recursion method is not valid because not suitable for large number so we go for other 3 options....