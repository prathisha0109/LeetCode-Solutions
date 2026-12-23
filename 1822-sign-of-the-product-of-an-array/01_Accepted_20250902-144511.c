int arraySign(int* nums, int numsSize) {
int pos=0;
int neg=0;
for(int i=0;i<numsSize;i++){
    if(nums[i]==0)return 0;
    if(nums[i]<0)
    neg++;
}
if(neg%2==0)return 1;
else
return -1;
}
