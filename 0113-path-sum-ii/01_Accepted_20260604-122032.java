/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<List<Integer>> ans  =  new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        backtracking(root, targetSum, new ArrayList<>());
        return ans;
    }
    public void backtracking(TreeNode root, int targetSum, List<Integer> path){
        if(root == null){
            return ;
        }
        path.add(root.val);
        targetSum -= root.val;
        if(root.left == null && root.right==null && targetSum ==0){
            ans.add(new ArrayList<>(path));
        } 
        backtracking(root.left, targetSum,path);
        backtracking(root.right, targetSum,path);
         path.remove(path.size() - 1); // backtracking
    }
}