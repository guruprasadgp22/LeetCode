class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] x: prerequisites) {
            int u = x[0];
            int v = x[1];
            adj.get(u).add(v);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] recursive = new boolean[numCourses];
        for(int i=0;i<numCourses;i++) {
            if(!visited[i]) {
                if(DFS(i, visited, recursive, adj)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean DFS(int u, boolean[] visited, boolean[] recursive, ArrayList<ArrayList<Integer>> adj) {
        visited[u] = true;
        recursive[u] = true;
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                if(DFS(v, visited, recursive, adj)) {
                    return true;
                }
            } else if(recursive[v]) {
                return true;
            }
        }

        recursive[u] = false;
        return false;
    }
}
