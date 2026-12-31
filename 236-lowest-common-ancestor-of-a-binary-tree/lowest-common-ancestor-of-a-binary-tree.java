class Solution {

    TreeNode ans = null;

    public TreeNode lowestCommonAncestor(TreeNode root,
                                         TreeNode p,
                                         TreeNode q) {

        find(root, p, q);

        return ans;
    }

    public int find(TreeNode node, TreeNode p, TreeNode q) {

        // Base case
        if (node == null) {
            return 0;
        }

        // Count nodes in left and right subtree
        int left = find(node.left, p, q);

        int right = find(node.right, p, q);

        // Check if current node is p or q
        int self = 0;

        if (node == p || node == q) {
            self = 1;
        }

        // Total number of target nodes
        int total = left + self + right;

        // First node containing both p and q
        if (total == 2 && ans == null) {
            ans = node;
        }

        return total;
    }
}