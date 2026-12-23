class Solution {
    public boolean isSameAfterReversals(int num) {
        int original=num;
        int rem=0;
        int rev=0;
        int rev1=0;
        while(num>0){
            rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        while(rev>0){
            rem=rev%10;
            rev1=rev1*10+rem;
            rev=rev/10;
        }
        return original==rev1;
    }
}