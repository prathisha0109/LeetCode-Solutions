int minOperations(int* nums, int numsSize, int k) {
    int freq[51];
    int n= numsSize;
    int collection =0;
    int c=0;
    for(int i=n-1;i>=0;i--){
        c++;
        if(freq[nums[i]]==0 && nums[i]<=k){
            collection = c;
        }
        freq[nums[i]]++;
    }
    return collection;
}