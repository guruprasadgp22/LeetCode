class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++) {
            int[] x = graph[i];
            for(int ele: x) {
                adj.get(i).add(ele);
                adj.get(ele).add(i);
            }
        }

        int[] visited = new int[n];
        Arrays.fill(visited, -1);
        for(int i=0;i<n;i++) {
            if(visited[i] == -1) {
                if(!DFS(i, adj, visited, 0)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean DFS(int source, ArrayList<ArrayList<Integer>> adj, int[] visited, int curCol) {
        visited[source] = curCol;

        for(int v: adj.get(source)) {
            if(visited[v] == curCol) {
                return false;
            }

            if(visited[v] == -1) {
                if(!DFS(v, adj, visited, 1 - visited[source])) {
                    return false;
                }
            }
        }

        return true;
    }
}
