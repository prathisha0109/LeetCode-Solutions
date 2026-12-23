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
    List<String> res = new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        path(root,res,"");
        return res;
    }
    private void path(TreeNode root, List<String> res, String k){
        if(root == null){
            return ;
        }
        k+=root.val;
        if(root.left == null && root.right == null)//leaf node
     { res.add(k);
        return;
        }

        path(root.left,res,k+"->");
        path(root.right,res,k+"->");
    }
}