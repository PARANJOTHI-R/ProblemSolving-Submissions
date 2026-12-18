import java.util.Arrays;
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                long sum = preCost[j + 1] - preCost[i];
                long curr = preNums[j + 1] * sum
                          + (long) k * (preCost[n] - preCost[i]);
                dp[i] = Math.min(dp[i], curr + dp[j + 1]);
            }
        }
        return dp[0];
    }
}