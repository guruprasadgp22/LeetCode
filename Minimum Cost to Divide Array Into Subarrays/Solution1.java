class Solution {
    int n;
    int[] prefixNums;
    int[] prefixCost;
    long[] dp;
    public long minimumCost(int[] nums, int[] cost, int k) {
        n = nums.length;
        
        prefixNums = new int[n];
        prefixNums[0] = nums[0];
        prefixCost = new int[n];
        prefixCost[0] = cost[0];
        for(int i=1;i<n;i++) {
            prefixNums[i] = prefixNums[i-1] + nums[i];
            prefixCost[i] = prefixCost[i-1] + cost[i];
        }

        dp = new long[n+1];
        Arrays.fill(dp, -1);

        return solve(0, k);
    }

    private long solve(int l, int k) {
        if(l == n) {
            return 0;
        }

        if(dp[l] != -1) {
            return dp[l];
        }

        long result = Long.MAX_VALUE;
        long costBeforeL = l > 0? prefixCost[l-1]: 0;
        long remainingCost = prefixCost[n-1] - costBeforeL;
        for(int r=l;r<n;r++) {
            long subArrCostSum = prefixCost[r] - costBeforeL;
            long currSubArr = subArrCostSum * prefixNums[r] + k * remainingCost;
            result = Math.min(result, currSubArr + solve(r + 1, k));
        }
        return dp[l] = result;
    }
}
