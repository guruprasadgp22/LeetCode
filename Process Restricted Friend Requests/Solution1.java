class Solution {
    int[] parent;
    int[] rank;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for(int i=0;i<n;i++) {
            parent[i] = i;
        }

        rank = new int[n];
        int i = 0;
        boolean[] res = new boolean[requests.length];
        for(int[] x: requests) {
            int u = x[0];
            int v = x[1];

            int parentU = find(u);
            int parentV = find(v);

            boolean isValid = true;

            if(parentU != parentV) {
                for(int[] y: restrictions) {
                    int p = y[0];
                    int q = y[1];

                    int parentP = find(p);
                    int parentQ = find(q);

                    if((parentP == parentU && parentQ == parentV) || (parentP == parentV && parentQ == parentU)) {
                        isValid = false;
                        break;
                    }
                }
            }

            if(isValid) {
                union(u, v);
            }
            res[i++] = isValid;
        }

        return res;
    }

    private void union(int u, int v) {
        int parentU = find(u);
        int parentV = find(v);

        if(parentU == parentV) {
            return;
        }

        if(rank[parentU] == rank[parentV]) {
            parent[parentV] = parentU;
            rank[parentU]++;
        } else if(rank[parentU] > rank[parentV]) {
            parent[parentV] = parentU;
        } else {
            parent[parentU] = parentV;
        }
    }

    private int find(int x) {
        if(x == parent[x]) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }
}
