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
    public boolean flipEquiv(TreeNode root1, TreeNode root2) {

        // Both nodes are null
        if (root1 == null && root2 == null) {
            return true;
        }

        // One node is null
        if (root1 == null || root2 == null) {
            return false;
        }

        // Values are different
        if (root1.val != root2.val) {
            return false;
        }

        // Normal arrangement
        boolean normal =
            flipEquiv(root1.left, root2.left) &&
            flipEquiv(root1.right, root2.right);

        // Flipped arrangement
        boolean flipped =
            flipEquiv(root1.left, root2.right) &&
            flipEquiv(root1.right, root2.left);

        return normal || flipped;
    }
}