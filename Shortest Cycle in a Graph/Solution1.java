class Solution {
    public int findShortestCycle(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] x: edges) {
            int u = x[0];
            int v = x[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int res = Integer.MAX_VALUE;
        for(int i=0;i<n;i++) {
            int[] distance = new int[n];
            Arrays.fill(distance, -1);
            int[] parent = new int[n];
            Arrays.fill(parent, -1);

            Queue<Integer> queue = new LinkedList<>();
            queue.add(i);
            distance[i] = 0;

            while(!queue.isEmpty()) {
                int u = queue.poll();

                for(int v: adj.get(u)) {
                    if(distance[v] == -1) {
                        distance[v] = distance[u] + 1;
                        parent[v] = u;
                        queue.add(v); 
                    } else if(v != parent[u]) {
                        int len = distance[u] + distance[v] + 1;
                        res = Math.min(res, len);
                    }
                }
            }
        }

        return res == Integer.MAX_VALUE? -1: res;
    }
}
