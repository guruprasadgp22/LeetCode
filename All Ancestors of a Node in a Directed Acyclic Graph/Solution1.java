class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] x : edges) {
            int u = x[0];
            int v = x[1];
            adj.get(v).add(u);
        }

        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            res.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[n];
            DFS(i, visited, adj);

            for (int j = 0; j < n; j++) {
                if (i != j && visited[j]) {
                    res.get(i).add(j);
                }
            }
        }

        return res;
    }

    private void DFS(int u, boolean[] visited, ArrayList<ArrayList<Integer>> adj) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                DFS(v, visited, adj);
            }
        }
    }
}
