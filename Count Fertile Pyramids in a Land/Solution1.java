class Solution {
    public int countPyramids(int[][] grid) {
        int[][] reverse = new int[grid.length][];
        int[][] arr = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            arr[i] = grid[i].clone();
            reverse[i] = grid[grid.length - i - 1].clone();
        }
        
        return count(arr) + count(reverse);
    }

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int result = 0;
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1 && grid[i - 1][j] >= 1) {
                    grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                    result += grid[i][j] - 1;
                }
            }
        }

        return result;
    }
}
