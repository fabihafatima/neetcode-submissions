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
    public int goodNodes(TreeNode root) {
        int maxVisited = Integer.MIN_VALUE;
        int goodNodesCount =0;
     
        //
        goodNodesCount = dfs(root,maxVisited,goodNodesCount);
        return goodNodesCount;
    }
    private int dfs(TreeNode curr, int maxVisited,int gCount){
        // base case 
        if(curr==null) return gCount;
        if(curr.val>=maxVisited){
            gCount++;
            maxVisited = curr.val;
        }
       return gCount + dfs(curr.left,maxVisited, 0)+dfs(curr.right,maxVisited, 0);
    }
}
