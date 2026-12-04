class Solution {
    int returnable = Integer.MIN_VALUE;

    public int flow(TreeNode root) {
        if (root == null) return 0;

        int leftPath = flow(root.left);
        int rightPath = flow(root.right);

        int current = root.val;

        leftPath = Math.max(0, leftPath);
        rightPath = Math.max(0, rightPath);

        returnable = Math.max(
            returnable,
            current + leftPath + rightPath
        );

        return current + Math.max(leftPath, rightPath);
    }

    public int maxPathSum(TreeNode root) {
        returnable = Integer.MIN_VALUE;
        flow(root);
        return returnable;
    }
}