class Solution {
    int[] dp;
    public int maxProfit(int n, int[][] edges, int[] score) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] inDegree = new int[n];
        for (int[] x : edges) {
            int u = x[0];
            int v = x[1];
            adj.get(u).add(v);
            inDegree[v]++;
        }
        dp = new int[1 << n];
        Arrays.fill(dp, -1);
        return solve(0, adj, score, inDegree, n);
    }

    private int solve(int mask, ArrayList<ArrayList<Integer>> adj, int[] score, int[] inDegree, int n) {
        if (mask == (1 << n) - 1) {
            return 0;
        }

        if(dp[mask] != -1) {
            return dp[mask];
        }

        int pos = Integer.bitCount(mask) + 1;
        int res = 0;
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0) {
                continue;
            }

            if (inDegree[i] != 0) {
                continue;
            }

            for (int v : adj.get(i)) {
                inDegree[v]--;
            }

            res = Math.max(res, pos * score[i] + solve(mask | (1 << i), adj, score, inDegree, n));

            for (int v : adj.get(i)) {
                inDegree[v]++;
            }
        }

        return dp[mask] = res;
    }
}
