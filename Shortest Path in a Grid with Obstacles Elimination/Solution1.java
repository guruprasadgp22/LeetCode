class Solution {
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] directions = { { 0, -1 }, { 1, 0 }, { 0, 1 }, { -1, 0 } };
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[] { 0, 0, k });
        boolean[][][] visited = new boolean[m + 1][n + 1][k + 1];

        int res = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            while (size > 0) {
                int[] temp = queue.poll();
                int i = temp[0];
                int j = temp[1];
                int ob = temp[2];

                if (i == m - 1 && j == n - 1) {
                    return res;
                }

                for (int[] x : directions) {
                    int p = x[0] + i;
                    int q = x[1] + j;

                    if (p < 0 || q < 0 || p >= m || q >= n) {
                        continue;
                    }

                    if (grid[p][q] == 0 && !visited[p][q][ob]) {
                        visited[p][q][ob] = true;
                        queue.add(new int[] { p, q, ob });
                    } else if (grid[p][q] == 1 && ob > 0 && !visited[p][q][ob - 1]) {
                        visited[p][q][ob - 1] = true;
                        queue.add(new int[] { p, q, ob - 1 });
                    }
                }
                size--;
            }
            res++;
        }

        return -1;
    }
}
