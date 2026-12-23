class Solution {
    public int addDigits(int num) {
        int rem = num%10;
        int tens=num/10;
        int ans=rem + tens;
        while(ans>9){
            tens=ans/10;
            rem=ans%10;
            ans= rem+tens;

        }
        return ans;
    }
}