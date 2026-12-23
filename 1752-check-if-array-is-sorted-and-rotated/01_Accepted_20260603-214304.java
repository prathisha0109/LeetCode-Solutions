class Solution {
    int break_count=0;
    public boolean check(int[] nums) {
    for(int i=0;i< nums.length;i++){
        if(nums[i]>nums[(i+1)%nums.length]){
            break_count+=1;
        }
    }
    return break_count<=1;
    }
}