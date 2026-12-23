int alternateDigitSum(int n) {
    int rev=0;
    while(n!=0){
 int ld=n%10;
 rev=rev*10+ld;
n=n/10;
    }
    int sign=1;
    int sum=0;
while(rev!=0){
    int r=rev%10;
    sum+=sign*r;
    sign*=-1;
  rev = rev/10;
}
return sum;
}