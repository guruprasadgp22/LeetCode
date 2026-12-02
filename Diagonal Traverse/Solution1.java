class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] res = new int[m*n];
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                int key = i + j;
                map.computeIfAbsent(key, k->new ArrayList<>()).add(mat[i][j]);
            }
        }
        int i = 0;
        for(Map.Entry<Integer, List<Integer>> entry: map.entrySet()) {
            int key = entry.getKey();
            List<Integer> ls = entry.getValue();
            if(key % 2 == 0) {
                Collections.reverse(ls);
            }

            for(int ele: ls) {
                res[i++] = ele;
            }
        }

        return res;
    }
}
