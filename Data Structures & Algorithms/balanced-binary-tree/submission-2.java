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

    private boolean balanced = true; 

    private int traversal(TreeNode node){
        // if(node.left == null || node.right == null){
        //     System.out.println(node.val);
        //     set.add(height);
        // }
        // if(node.left != null){
        //     traversal(set, node.left, height+1);
        // }
        // if(node.right != null){
        //     traversal(set, node.right, height+1);
        // }
        if(node == null)return 0;

        int l = traversal(node.left);
        int r = traversal(node.right);

        if(Math.abs(l - r) > 1)this.balanced = false;

        return Math.max(l,r) + 1;
    }

    public boolean isBalanced(TreeNode root) {
        HashSet<Integer> leafNodeHeights = new HashSet<>();

        //traverse and maintain heaigh , enconter leaf inset in hash set, see the height
    if(root == null) return true;
        traversal(root);

        // if(leafNodeHeights.size() > 2) return false;
        return this.balanced;        
  

    }
}
