class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        int[] prefixNums = new int[n];
        prefixNums[0] = nums[0];
        int[] prefixCost = new int[n];
        prefixCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i];
            prefixCost[i] = prefixCost[i - 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        for (int l = n - 1; l >= 0; l--) {
            long result = Long.MAX_VALUE;
            long costBeforeL = l > 0 ? prefixCost[l - 1] : 0;
            long remainingCost = prefixCost[n - 1] - costBeforeL;
            for (int r = l; r < n; r++) {
                long subArrCostSum = prefixCost[r] - costBeforeL;
                long currSubArr = subArrCostSum * prefixNums[r] + k * remainingCost;
                result = Math.min(result, currSubArr + dp[r+1]);
            }
            dp[l] = result;
        }   

        return dp[0];
    }
}
