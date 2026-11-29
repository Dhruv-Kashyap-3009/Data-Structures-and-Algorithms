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
    int pairs = 0;

    private boolean isLeaf(TreeNode root) {
        return root != null && root.left == null && root.right == null;
    }

    private void dfs(TreeNode root, Map<TreeNode, TreeNode> parent, Set<TreeNode> visited, int distance, TreeNode start) {

        if (root == null || distance < 0 || visited.contains(root))
            return;

        visited.add(root);

        if (root != start && isLeaf(root)) {
            pairs++;
            return;
        }

        if (parent.get(root) != null)
            dfs(parent.get(root), parent, visited, distance - 1, start);

        if (root.left != null)
            dfs(root.left, parent, visited, distance - 1, start);

        if (root.right != null)
            dfs(root.right, parent, visited, distance - 1, start);
    }

    private void inorder(TreeNode root, Map<TreeNode, TreeNode> parent, List<TreeNode> leaf) {
        if (root == null) return;

        if (isLeaf(root)) {
            leaf.add(root);
            return;
        }

        if (root.left != null) parent.put(root.left, root);
        if (root.right != null) parent.put(root.right, root);

        inorder(root.left, parent, leaf);
        inorder(root.right, parent, leaf);
    }

    public int countPairs(TreeNode root, int distance) {
        pairs = 0;

        Map<TreeNode, TreeNode> parent = new HashMap<>();
        parent.put(root, null);

        List<TreeNode> leaf = new ArrayList<>();
        inorder(root, parent, leaf);

        for (TreeNode node : leaf) {
            Set<TreeNode> visited = new HashSet<>();
            dfs(node, parent, visited, distance, node);
        }

        return pairs / 2;
    }
}