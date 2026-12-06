class Solution {
    public void dfs(Map<Integer, List<Integer>> adj, int node, List<int[]> result) {
        while (!adj.getOrDefault(node, new ArrayList<>()).isEmpty()) {
            List<Integer> neighbours = adj.get(node);
            int neighbour = neighbours.remove(neighbours.size() - 1);

            dfs(adj, neighbour, result);

            result.add(new int[] { node, neighbour });
        }
    }

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        int startingNode = pairs[0][0];

        for (int[] pair : pairs) {
            int u = pair[0];

            if (outDegree.getOrDefault(u, 0) - inDegree.getOrDefault(u, 0) == 1) {
                startingNode = u;
                break;
            }
        }

        List<int[]> result = new ArrayList<>();

        dfs(adj, startingNode, result);

        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }
}