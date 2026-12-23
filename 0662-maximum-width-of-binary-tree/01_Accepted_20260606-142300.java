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
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q=new LinkedList<>();
        int f=0;
        int l=0;
        int max=0;
        if(root==null) return 0;
        q.offer(new Pair(root,0));
        while(!q.isEmpty()){
            int s=q.size();
            for(int i=0;i<s;i++){
                Pair temp=q.poll();
                if(i==0){
                    f=temp.idx;
                }if(i==s-1) l=temp.idx;
                
                if(temp.node.left!=null){
                    q.offer(new Pair(temp.node.left,2*temp.idx+1));
                }if(temp.node.right!=null){
                    q.offer(new Pair(temp.node.right,2*temp.idx+2));
                }
            }max=Math.max(max,l-f+1);
        }return max;
    } 
}class Pair{
    TreeNode node;
    int idx;
    Pair(TreeNode node,int idx){
        this.node=node;
        this.idx=idx;
    }
}