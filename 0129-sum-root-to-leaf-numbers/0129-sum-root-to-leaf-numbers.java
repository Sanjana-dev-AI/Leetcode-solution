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

    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    public int dfs(TreeNode root, int currentSum) {

        if (root == null) {
            return 0;
        }

        // Current number update
        currentSum = currentSum * 10 + root.val;

        // Leaf node
        if (root.left == null && root.right == null) {
            return currentSum;
        }

        // Left + Right subtree
        int leftSum = dfs(root.left, currentSum);

        int rightSum = dfs(root.right, currentSum);

        return leftSum + rightSum;
    }
}