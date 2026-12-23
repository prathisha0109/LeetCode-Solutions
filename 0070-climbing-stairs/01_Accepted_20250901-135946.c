int climbStairs(int n) {
  if(n<=1){
    return n;
  }
  int current=0;
  int prev1=0;
  int prev2=1;
  for(int i=1;i<=n;i++){
    current=prev1+prev2;
    prev1=prev2;
    prev2=current;
  }
  return current;
}