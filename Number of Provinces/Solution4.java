class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count = 0;
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                DFS(i, visited, isConnected);
                count++;
            }
        }

        return count;
    }

    private void DFS(int u, boolean[] visited, int[][] graph) {
        visited[u] = true;
        for (int v = 0; v < graph.length; v++) {
            if (u != v && graph[u][v] == 1 && !visited[v]) {
                DFS(v, visited, graph);
            }
        }
    }
}
