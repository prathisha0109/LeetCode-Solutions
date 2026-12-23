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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        //base condition
        if(root==null){
            return result; // is my root node in empty i will return empty list
        }
        queue.offer(root);
        boolean lefttoright =true;
        while(!queue.isEmpty()){
            int size = queue.size();
            List<Integer> lst =new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode a=queue.poll();
                if(!lefttoright){
                lst.addFirst(a.val);
                }else{
                    lst.add(a.val);
                }
                if(a.left!=null){
                    queue.offer(a.left);
                }
                if(a.right!=null){
                    queue.offer(a.right);
                }
            }

                lefttoright=!lefttoright;
                result.add(lst); 
        }
        return result;
        
    }
}