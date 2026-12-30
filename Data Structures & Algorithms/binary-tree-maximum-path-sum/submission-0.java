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

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    public int dfs(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Find maximum path sum from left and right
        int leftSum = Math.max(0, dfs(root.left));
        int rightSum = Math.max(0, dfs(root.right));

        // Calculate path passing through current node
        int currentSum = root.val + leftSum + rightSum;

        // Update global maximum
        maxSum = Math.max(maxSum, currentSum);

        // Return maximum one-sided path to parent
        return root.val + Math.max(leftSum, rightSum);
    }
}
