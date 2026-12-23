int maxSubArray(int* nums, int numsSize) {
int ms=INT_MIN;
int cs=0;
    for(int i=0;i<numsSize;i++){
        cs+=nums[i];
            ms=ms<cs?cs:ms;
            if(cs<0) cs=0;
        }
    return ms;
}