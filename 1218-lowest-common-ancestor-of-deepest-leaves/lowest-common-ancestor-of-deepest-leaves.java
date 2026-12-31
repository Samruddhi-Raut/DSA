class Solution {
    TreeNode ans = null;
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        if(left>right)lcaDeepestLeaves(root.left);
        else if(left<right)lcaDeepestLeaves(root.right);
        else if(left==right) ans= root;
        return ans;
    }
    public int maxDepth(TreeNode root){
        if(root==null) return 0;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return 1+Math.max(left,right);
    }
}