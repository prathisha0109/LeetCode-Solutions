

int fib(int n){
    int current =0;
    int prev1=0;
    int prev2=1;
if(n<=1){
    return n;
}
for(int i=2;i<=n;i++){
     current = prev1+prev2;
    prev1=prev2;
    prev2=current;
}
return current;

}