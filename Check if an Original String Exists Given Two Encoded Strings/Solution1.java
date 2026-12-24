class Solution {
    int m;
    int n;
    int[][][] dp;
    public boolean possiblyEquals(String s1, String s2) {
        m = s1.length();
        n = s2.length();
        dp = new int[m+1][n+1][2001];
        for(int[][] x: dp) {
            for(int[] y: x) {
                Arrays.fill(y, -1);
            }
        }
        return solve(0, 0, 0, s1, s2);
    }

    private boolean solve(int i, int j, int diff, String s1, String s2) {
        if (i == m && j == n) {
            return diff == 0;
        }

        if(dp[i][j][diff+1000] != -1) {
            return dp[i][j][diff + 1000] == 1? true: false;
        }

        if (i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';
                if (solve(k + 1, j, diff + num, s1, s2)) {
                    dp[i][j][diff + 1000] = 1;
                    return true;
                }
            }
        }

        if (j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';
                if (solve(i, k + 1, diff - num, s1, s2)) {
                    dp[i][j][diff + 1000] = 1;
                    return true;
                }
            }
        }

        if (j < n && diff > 0 && Character.isLetter(s2.charAt(j))) {
            if (solve(i, j+1, diff - 1, s1, s2)) {
                dp[i][j][diff + 1000] = 1;
                return true;
            }
        }

        if (i < m && diff < 0 && Character.isLetter(s1.charAt(i))) {
            if (solve(i+1, j, diff + 1, s1, s2)) {
                dp[i][j][diff + 1000] = 1;
                return true;
            }
        }

        if (i < m && j < n && diff == 0 && s1.charAt(i) == s2.charAt(j)) {
            if (solve(i + 1, j + 1, diff, s1, s2)) {
                dp[i][j][diff + 1000] = 1;
                return true;
            }
        }

        dp[i][j][diff + 1000] = 0;
        return false;
    }
}
