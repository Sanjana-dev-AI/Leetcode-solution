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
import java.util.*;

class Solution {

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> path = new ArrayList<>();

        dfs(root, targetSum, path, result);

        return result;
    }

    public void dfs(TreeNode root, int targetSum,
                    List<Integer> path,
                    List<List<Integer>> result) {

        if (root == null) {
            return;
        }

        // Add current node
        path.add(root.val);

        // Check leaf node
        if (root.left == null && root.right == null
                && root.val == targetSum) {

            result.add(new ArrayList<>(path));
        }

        // Left subtree
        dfs(root.left, targetSum - root.val, path, result);

        // Right subtree
        dfs(root.right, targetSum - root.val, path, result);

        // Backtracking
        path.remove(path.size() - 1);
    }
}