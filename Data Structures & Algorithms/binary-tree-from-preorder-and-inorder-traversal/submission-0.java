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
    
    
    private TreeNode build(int l, int r, int preIdx, int[] preorder, int[] inorder){
        
        //find currIdx from preIdx using bindary search
        int currIdx = -1;
        for(int i = l; i<=r; i++){
            if(inorder[i] == preorder[preIdx]){
                currIdx = i;
                break;
            }

        }
        if(currIdx == -1)return null;

        TreeNode curr = new TreeNode(preorder[preIdx]);
        
        // l and currIdx-1 has preIdx
        TreeNode left = build( l, currIdx-1, preIdx+1, preorder, inorder);

        // currIdx+1 and r has preIdx
        TreeNode right = build( currIdx+1, r, preIdx + currIdx- l + 1, preorder, inorder);

        curr.left = left;
        curr.right = right;

        return curr;
    }
    
    
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // InOrder - L M R

        return build( 0, inorder.length-1, 0, preorder, inorder);

    }
}
