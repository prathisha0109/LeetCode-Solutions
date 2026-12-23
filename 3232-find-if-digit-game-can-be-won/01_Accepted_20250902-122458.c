bool canAliceWin(int* nums, int numsSize) {
    int sd = 0, dd = 0, total = 0;
    for (int i = 0; i < numsSize; i++) {
        total += nums[i];
        if (nums[i] < 10) {
            sd += nums[i];   // single-digit sum
        } else {
            dd += nums[i];   // double-digit sum
        }
    }
    if (sd > total - sd) return true;
    if (dd > total - dd) return true;
    return false;
}