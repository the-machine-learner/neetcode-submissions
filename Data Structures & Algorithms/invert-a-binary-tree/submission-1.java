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
    public TreeNode invertTree(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();

        if(root == null)return root;

        stack.offerLast(root);

        while(!stack.isEmpty()){
            TreeNode current = stack.pollLast();

            TreeNode left = current.left;
            TreeNode right = current.right;

            current.left = right;
            current.right = left;

            if(left != null)stack.offerLast(left);
            if(right != null) stack.offerLast(right);
        }

        return root;
    }
}
