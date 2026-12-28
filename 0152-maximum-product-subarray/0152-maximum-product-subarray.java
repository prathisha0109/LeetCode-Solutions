class Solution {
    public int maxProduct(int[] nums) {
        int maxend = nums[0];
        int minend = nums[0];
        int ans = nums[0];
        for(int i=1;i<nums.length;i++){
            int curr = nums[i];
        if(curr<0){
            int temp = maxend;
            maxend = minend;
            minend = temp;
        }
        maxend  = Math.max(curr, maxend*curr);
        minend = Math.min(curr, minend*curr);
        ans = Math.max(ans,maxend);}
        return ans;
    }
}