class Solution {
    int m;
    int n;
    int[][] dp;
    public int findLength(int[] nums1, int[] nums2) {
        m = nums1.length;
        n = nums2.length;
        int best = 0;
        dp = new int[m][n];
        for(int[] x: dp) {
            Arrays.fill(x, -1);
        }
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                best = Math.max(best, solve(i, j, nums1, nums2));
            }
        }
        return best;
    }

    private int solve(int i, int j, int nums1[], int nums2[]) {
        if(i >= m || j>= n || nums1[i] != nums2[j]) {
            return 0;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        return dp[i][j] = 1 + solve(i+1, j+1, nums1, nums2);
    }
}
