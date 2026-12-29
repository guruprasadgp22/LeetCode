class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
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
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<numCourses;i++) {
            if(!visited[i]) {
                if(DFS(i, adj, visited, recursive, stack)) {
                    return new int[]{};
                }
            }
        } 

        int[] res = new int[numCourses];
        int i = numCourses;
        while(!stack.isEmpty()) {
            res[--i] = stack.pop();
        }

        return res;
    }

    private boolean DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] recursive, Stack<Integer> stack) {
        visited[u] = true;
        recursive[u] = true;
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                if(DFS(v, adj, visited, recursive, stack)) {
                    return true;
                }
            } else if(recursive[v]) {
                return true;
            }
        }

        stack.add(u);
        recursive[u] = false;
        return false;
    }
}
