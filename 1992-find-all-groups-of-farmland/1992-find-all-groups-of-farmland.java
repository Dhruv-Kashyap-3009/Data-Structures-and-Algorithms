class Solution {
    private int[] bfs(int[][] land, int i, int j) {
        int m = land.length;
        int n = land[0].length;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i, j});

        land[i][j] = 0;

        int endRow = i;
        int endCol = j;

        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            endRow = Math.max(endRow, r);
            endCol = Math.max(endCol, c);

            for (int[] dir : dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n
                    && land[nr][nc] == 1) {

                    land[nr][nc] = 0;
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        return new int[]{endRow, endCol};
    }
    public int[][] findFarmland(int[][] land) {
        List<int[]> ans = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==0) continue;

                int sRow = i;
                int sCol = j;

                int[] end = bfs(land, i, j);

                ans.add(new int[]{sRow, sCol, end[0], end[1]});
            }
        }

        int size = ans.size();
        int[][] answer = new int[size][4];

        for(int i=0;i<size;i++){
            answer[i] = ans.get(i).clone();
        }

        return answer;
    }
}