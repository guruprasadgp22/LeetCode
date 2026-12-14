class Solution {
    int[][] dp;
    int n;

    public int change(int amount, int[] coins) {
        n = coins.length;
        dp = new int[n + 1][amount + 1];
        for (int[] x : dp) {
            Arrays.fill(x, -1);
        }
        return solve(0, amount, coins);
    }

    private int solve(int i, int amount, int[] coins) {
        if (amount == 0) {
            return 1;
        }

        if (i == coins.length) {
            return 0;
        }

        if (dp[i][amount] != -1) {
            return dp[i][amount];
        }

        int take = 0;
        if (coins[i] <= amount) {
            take = solve(i, amount - coins[i], coins);
        }

        int skip = solve(i + 1, amount, coins);
        return dp[i][amount] = (skip + take);
    }
}
