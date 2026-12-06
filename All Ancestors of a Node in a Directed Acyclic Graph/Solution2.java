class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] x : edges) {
            int u = x[0];
            int v = x[1];
            adj.get(u).add(v);
        }

        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                DFS(i, visited, adj, stack);
            }
        }

        ArrayList<TreeSet<Integer>> set = new ArrayList<>();
        for(int i=0;i<n;i++) {
            set.add(new TreeSet<>());
        }

        while(!stack.isEmpty()) {
            int u = stack.pop();
            for(int v: adj.get(u)) {
                set.get(v).add(u);
                set.get(v).addAll(set.get(u));
            }
        }

        List<List<Integer>> res = new ArrayList<>();
        for (TreeSet<Integer> s : set) {
            res.add(new ArrayList<>(s));
        }

        return res;
    }

    private void DFS(int u, boolean[] visited, ArrayList<ArrayList<Integer>> adj, Stack<Integer> stack) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                DFS(v, visited, adj, stack);
            }
        }
        stack.add(u);
    }
}
