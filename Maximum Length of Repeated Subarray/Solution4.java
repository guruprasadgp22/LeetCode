class Solution {
    int m;
    int n;
    int[][] dp;
    public int findLength(int[] nums1, int[] nums2) {
        m = nums1.length;
        n = nums2.length;
        dp = new int[m+1][n+1];
        for(int[] x: dp) {
            Arrays.fill(x, -1);
        }
        int best = 0;
        for(int i=m;i>0;i--) {
            for(int j=n;j>0;j--) {
                best = Math.max(best, solve(i, j, nums1, nums2));
            }
        }

        return best;
    }

    private int solve(int i, int j, int[] nums1, int nums2[]) {
        if(i == 0 || j == 0 || nums1[i-1] != nums2[j-1]) {
            return 0;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        return dp[i][j] = 1 + solve(i-1, j-1, nums1, nums2);
    }
}
