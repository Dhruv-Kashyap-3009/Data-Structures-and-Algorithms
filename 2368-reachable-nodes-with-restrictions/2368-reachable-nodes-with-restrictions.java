class Solution {
    private int dfs(List<List<Integer>> adj, int node, boolean[] isVisited, Set<Integer> isRestricted){
        if(isVisited[node] || isRestricted.contains(node)) return 0;

        isVisited[node] = true;

        int nodes = 1;
        for(int neigh : adj.get(node)){
            nodes += dfs(adj, neigh, isVisited, isRestricted);
        }

        return nodes;
    }
    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++) adj.add(new ArrayList<>());

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] isVisited = new boolean[n];
        Set<Integer> isRestricted = new HashSet<>();
        for(int val : restricted) isRestricted.add(val);

        int maxNodes = 0;

        // for(int i=0;i<n;i++){
        //     if(!isVisited[i] && !isRestricted.contains(i)){
        //         int nodes = dfs(adj, i, isVisited, isRestricted);

        //         maxNodes = Math.max(maxNodes, nodes);
        //     }
        // }

        return dfs(adj, 0, isVisited, isRestricted);
    }
}