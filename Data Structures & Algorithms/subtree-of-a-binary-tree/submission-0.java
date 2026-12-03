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

    //can start from current ? 
        //check sub tree
    
    // move left 

    // move right 

    // ans = curr || left || right ;

    //check sub tree - full blown parallel traversal 

    // RETURN CURRENT && LEFT && RIGHT


    
    //current start || aligned 

    // private String treeToStr(TreeNode root){
        
    //     //BFS - insert # for null
    //    Deque<TreeNode> deque = new LinkedList<>();
    //     deque.offerLast(root);
        
    //     StringBuilder strTree = new StringBuilder();
        
        
    //     while (!deque.isEmpty()) {

    //         TreeNode current = deque.pollFirst();

    //         if (current == null) {
    //             strTree.append("#");
    //             continue;
    //         }

    //         strTree.append(Integer.toString(current.val));

    //         deque.offerLast(current.left);
    //         deque.offerLast(current.right);
    //     }

    //     //StringBuilder 
    //     return strTree.toString();
    // }
    
    private void inOrder(StringBuilder strTree, TreeNode root){
       
                strTree.append(Integer.toString(root.val));
        if(root.left != null) inOrder(strTree, root.left);
        else strTree.append("#");
        if(root.right != null) inOrder(strTree, root.right);
        else strTree.append("#");
    }

    private String treeToStr(TreeNode root){
        
        //BFS - insert # for null
       Deque<TreeNode> deque = new LinkedList<>();
        deque.offerLast(root);
        
        StringBuilder strTree = new StringBuilder();
        

        //inOder

        inOrder(strTree, root);
        
        // while (!deque.isEmpty()) {

        //     TreeNode current = deque.pollFirst();

        //     if (current == null) {
        //         strTree.append("#");
        //         continue;
        //     }

        //     strTree.append(Integer.toString(current.val));

        //     deque.offerLast(current.left);
        //     deque.offerLast(current.right);
        // }

        //StringBuilder 
        return strTree.toString();
    }


    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        
        //convert to array
        String superTree = treeToStr(root);
        String subTree = treeToStr(subRoot); 
        System.out.println("superTree: " + superTree);
        System.out.println("subTree: " + subTree);
        return superTree.contains(subTree);
        //sub string matching using kmp algo, //card of lsp and then mathc against array 

    }
}
