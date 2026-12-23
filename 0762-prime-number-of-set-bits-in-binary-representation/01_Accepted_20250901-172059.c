 int SetBitCount(int n){
    int c=0;
    while(n!=0){
        if(n&1==1){
            c++;
        }
        n=n>>1;
    }
    return c;
 }
int countPrimeSetBits(int left, int right) {
    int c=0;
   for(int i=left;i<=right;i++){
int s=SetBitCount(i);
if(s==2 || s==3 || s==5 || s==7 || s== 11 || s==13 || s==17 || s==19 || s==23 || s==29 || s==31)
c++;
}
return c;
}