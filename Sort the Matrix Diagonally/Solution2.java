class Solution {
    public int[][] diagonalSort(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++){
                int key = i - j;
                map.computeIfAbsent(key, k->new ArrayList<>()).add(mat[i][j]);
            }
        }   

        for(List<Integer> ls: map.values()) {
            ls.sort((a, b) -> {
                return Integer.compare(a, b);
            });
        }

        for(int i=m-1;i>=0;i--) {
            for(int j=n-1;j>=0;j--) {
                int key = i - j;
                mat[i][j] = map.get(key).removeLast();
            }
        }

        return mat;
    }
}
