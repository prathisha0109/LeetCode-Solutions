class Solution {
    public int subtractProductAndSum(int n) {
        int c=0;
        int p=1;
        int s=0;
        int res=0;
        while(n>0){
            int rem = n%10;
            n=n/10;
            p=p*rem;
            s=s+rem;
            res=p-s;
        }
        return res;
    }
}