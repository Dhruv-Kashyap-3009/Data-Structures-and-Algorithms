class Solution {
    private long dfs(List<List<Integer>> adj, int node, int[] baseTime){
        if(adj.get(node).size()==0) return baseTime[node];

        long latest = Long.MIN_VALUE;
        long earliest = Long.MAX_VALUE;

        for(int neigh : adj.get(node)){
            long temp = dfs(adj, neigh, baseTime);

            latest = Math.max(latest, temp);
            earliest = Math.min(earliest, temp);
        }

        long ownDuration = (latest - earliest) + baseTime[node];
        return latest + ownDuration;
    }
    public long finishTime(int n, int[][] edges, int[] baseTime) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++) adj.add(new ArrayList<>());

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
        }

        return dfs(adj, 0, baseTime);
    }
}