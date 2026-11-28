class Solution {
    ArrayList<ArrayList<Integer>> adj;
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        adj = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }

        for(int x[]: edges) {
            int u = x[0];
            int v = x[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        DFS(source, visited);
        return visited[source] && visited[destination];
    }

    private void DFS(int u, boolean[] visited) {
        visited[u] = true;
        for(int x: adj.get(u)) {
            if(!visited[x]) {
                DFS(x, visited);
            }
        }
    }
}
