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
class Pair{
    TreeNode node;
    int index;
    Pair(TreeNode node,int index){
        this.node=node;
        this.index=index;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q= new LinkedList<>();
        q.offer(new Pair(root,1));
        long max=0;
        while(!q.isEmpty()){
            int limit=q.size();
            long l=-1,r=-1;
            for(int i=0;i<limit;i++){
                Pair curr=q.poll();
                if(i==0) l=curr.index;
                if(i==limit-1) r=curr.index;
                if(curr.node.left!=null){
                    q.offer(new Pair(curr.node.left,2*curr.index+1));
                }
                if(curr.node.right!=null){
                    q.offer(new Pair(curr.node.right,2*curr.index+2));
                }
            }
            max=Math.max(max,r-l+1);
        }
        return (int)max;
    }
}