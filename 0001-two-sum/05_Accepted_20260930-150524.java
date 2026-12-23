
class Solution{
    public int[] twoSum(int[] nums, int target){
        int n = nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}













// import java.util.HashMap;
// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         int n = nums.length;
//         HashMap<Integer, Integer> map = new HashMap<>();
//         for(int i = 0 ;i<n;i++){
//             int needed = target - nums[i];
//             if(map.containsKey(needed)){
//                 return new int[]{map.get(needed), i};
//             }
//             map.put(nums[i],i);
//         }
//         return new int[]{};
//     }
// }