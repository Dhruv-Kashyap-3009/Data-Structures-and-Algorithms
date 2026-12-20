class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for (int i = 0; i < nums.length; i++) {
            long lo = nums[i], hi = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                lo = Math.min(lo, nums[j]);
                hi = Math.max(hi, nums[j]);
                ans += hi - lo;
            }
        }

        return ans;
    }
}