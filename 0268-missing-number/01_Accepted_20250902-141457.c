int missingNumber(int* nums, int numsSize) {
int sum = numsSize * (numsSize + 1) / 2;
    int s = 0;
    for (int i = 0; i < numsSize; i++) {
        s += nums[i];
    }
    return sum - s;
}