class Solution {
    public int[] findBall(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] res = new int[n];

        for(int ball = 0;ball <n;ball++) {
            int i = 0;
            int j = ball;
            boolean isValid = true;
            while(i < m && j < n) {
                if(grid[i][j] == 1) {
                    if(j == n-1 || grid[i][j+1] == -1) {
                        isValid = false;
                        break;
                    }
                    j++;
                } else {
                    if(j == 0 || grid[i][j-1] == 1) {
                        isValid = false;
                        break;
                    }
                    j--;
                }
                i++;
            }

            if(isValid) {
                res[ball] = j;
            } else {
                res[ball] = -1;
            }
        }

        return res;
    }
}
