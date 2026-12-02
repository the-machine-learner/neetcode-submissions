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
    public int maxDepth(TreeNode root) {

        if(root == null)return 0;

        // Deque<TreeNode> stack = new ArrayDeque<>();

        // stack.offerLast(root);

        // int depth = 1;
        // int ans = 0;

        int l = maxDepth(root.left);
        int r = maxDepth(root.right);

        int h = Math.max(l,r);

        return h+1; 


        // while(!stack.isEmpty()){
        //     // if(stack.left != null){
        //     //     depth++;
        //     //     ans = Math.max(depth, ans);
        //     //     stack.offerLast(stack.left);
        //     // }else if(stack.right != null){
        //     //     depth++;
        //     //     ans = Math.max(depth, ans);
        //     //     stack.offerLast(stack.right);
        //     // }else{
        //     //     depth--;
        //     //     stack.pollLast();
        //     // }

        //     // stack.offerLast(stack.left);

        // }

        //PollLast
        //PeekLast
        //OfferLast
    }
}
