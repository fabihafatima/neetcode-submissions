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
    public List<Integer> rightSideView(TreeNode root) {
       List<Integer> result = new ArrayList<>();
       dfs(root, 0, result);
       return result;
      
      
    }
    private void dfs(TreeNode root, int depth, List<Integer>result){
        if(root==null) return;
        if(depth==result.size()){
            if(root!=null) result.add(root.val);
        }
        if(root.right!=null) dfs(root.right, depth+1, result);
        if(root.left!=null) dfs(root.left, depth+1, result);
        
    }
}
