/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* distributeCandies(int candies, int num_people, int* returnSize) {
int *res = (int *)calloc (num_people ,(sizeof(int)));
int i=0;
int give=1;
while(candies>0){
    res[i]+=candies>give?give:candies;
    candies-=give;
    give++;
    i=(i+1)%num_people;
}
*returnSize=num_people;
return res;
}
