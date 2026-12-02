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

    private record Frame(TreeNode node, int depth) {}  
    
    public int maxDepth(TreeNode root) {
        
        if(root == null) return 0;

        int best = 0;

        Deque<Frame> stack = new ArrayDeque<>();

        stack.offerLast(new Frame(root,1));

        while(!stack.isEmpty()){
            Frame f = stack.pollLast();                   // Last + Last = stack (DFS)
            best = Math.max(best, f.depth());
            if (f.node().left != null)  stack.offerLast(new Frame(f.node().left,  f.depth() + 1));
            if (f.node().right != null) stack.offerLast(new Frame(f.node().right, f.depth() + 1));
        }

        return best;

    }
}
