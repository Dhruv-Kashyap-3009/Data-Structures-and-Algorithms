class Solution {
    private boolean isLeaf(TreeNode root) {
        return root.left == null && root.right == null;
    }

    private TreeNode dfs(TreeNode root, int limit, int sum) {
        if (root == null) return null;

        sum += root.val;

        if (isLeaf(root)) {
            return sum < limit ? null : root;
        }

        root.left = dfs(root.left, limit, sum);
        root.right = dfs(root.right, limit, sum);

        if (root.left == null && root.right == null) {
            return null;
        }

        return root;
    }

    public TreeNode sufficientSubset(TreeNode root, int limit) {
        return dfs(root, limit, 0);
    }
}