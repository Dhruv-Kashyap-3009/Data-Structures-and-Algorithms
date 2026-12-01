class Solution {
    private int calcTreeSize(List<List<Integer>> adj, int node, int[] subTree) {
        int size = 1;

        for (int child : adj.get(node)) {
            size += calcTreeSize(adj, child, subTree);
        }

        subTree[node] = size;
        return size;
    }

    public int countHighestScoreNodes(int[] parents) {
        int n = parents.length;

        int[] subTree = new int[n];

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 1; i < n; i++) {
            adj.get(parents[i]).add(i);
        }

        calcTreeSize(adj, 0, subTree);

        long maxScore = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {
            long score = 1;

            int parentSide = n - subTree[i];
            if (parentSide > 0) {
                score *= parentSide;
            }

            for (int child : adj.get(i)) {
                score *= subTree[child];
            }

            if (score > maxScore) {
                maxScore = score;
                count = 1;
            } else if (score == maxScore) {
                count++;
            }
        }

        return count;
    }
}