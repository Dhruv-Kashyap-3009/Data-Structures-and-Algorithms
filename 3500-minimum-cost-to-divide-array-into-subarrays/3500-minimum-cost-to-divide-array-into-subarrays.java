class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];

        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int l = 0; l < n; l++) {
            long base = dp[l] + k * (C[n] - C[l]);
            for (int r = l + 1; r <= n; r++) {
                long candidate = base + P[r] * (C[r] - C[l]);
                dp[r] = Math.min(dp[r], candidate);
            }
        }

        return dp[n];
    }
}