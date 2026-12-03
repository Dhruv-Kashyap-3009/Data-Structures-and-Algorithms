class Solution {
    long cost = 0L;
    private int dfs(List<List<Integer>> adj, int node, int parent, int seats){
        int countNodes = 1;

        for(int neigh : adj.get(node)){
            if(neigh == parent) continue;

            countNodes += dfs(adj, neigh, node, seats);
        }

        if(node != 0){
            cost += (countNodes + seats - 1) / seats;
        }

        return countNodes;
    }
    public long minimumFuelCost(int[][] roads, int seats) {
        int n = roads.length + 1;
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++) adj.add(new ArrayList<>());

        for(int[] road : roads){
            int u = road[0];
            int v = road[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        dfs(adj, 0, -1, seats);

        return cost;
    }
}