class Solution {
    int m;
    int n;
    int r;
    int c;
    int[][] directions = {{0, -1}, {1, 0}, {0, 1}, {-1, 0}};
    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<List<Integer>> arr = new ArrayList<>();
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(land[i][j] == 1) {
                    List<Integer> ans = new ArrayList<>();
                    ans.add(i);
                    ans.add(j);
                    r = -1;
                    c= -1;
                    DFS(i, j, land);
                    ans.add(r);
                    ans.add(c);
                    arr.add(ans);
                }
            }
        }    

        int i = 0;
        int[][] res = new int[arr.size()][4];
        for(int k=0;k<arr.size();k++) {
            int j = 0;
            for(int ele: arr.get(k)) {
                res[i][j++] = ele;
            }
            i++;
        }

        return res;
    }

    private void DFS(int i, int j, int[][] land) {
        land[i][j] = 0;
        r = Math.max(r, i);
        c = Math.max(c, j);

        for(int[] x: directions) {
            int p = x[0] + i;
            int q = x[1] + j;

            if(p < 0 || q < 0 || p >= m || q >= n) {
                continue;
            }

            if(land[p][q] == 1 ) {
                DFS(p, q, land);
            }
        }
    }
}
