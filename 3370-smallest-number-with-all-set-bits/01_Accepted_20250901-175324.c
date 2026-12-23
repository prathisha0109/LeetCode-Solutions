int smallestNumber(int n) {
int x=1;
while(x<n){
    x=x<<1;
    x=x|1;
}
return x;
}