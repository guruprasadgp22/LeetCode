class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                if(i != j && isConnected[i][j] == 1) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        int count = 0;
        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                DFS(i, visited, adj);
                count++;
            }
        }

        return count;
    }

    private void DFS(int u, boolean[] visited, ArrayList<ArrayList<Integer>> adj) {
        visited[u] = true;
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                DFS(v, visited, adj);
            }
        }
    }
}
