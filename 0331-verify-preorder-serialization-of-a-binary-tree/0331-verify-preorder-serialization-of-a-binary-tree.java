class Solution {
    int i = 0;

    private boolean checkTree(String[] tree) {
        if (i >= tree.length) return false;

        String node = tree[i++];

        if (node.equals("#")) return true;

        boolean left = checkTree(tree);
        boolean right = checkTree(tree);

        return left && right;
    }

    public boolean isValidSerialization(String preorder) {
        i = 0;
        String[] tree = preorder.split(",");

        return checkTree(tree) && i == tree.length;
    }
}