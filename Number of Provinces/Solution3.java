class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        int count = 0;
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                Queue<Integer> queue = new LinkedList<>();
                queue.add(i);
                visited[i] = true;

                while (!queue.isEmpty()) {
                    int u = queue.poll();
                    for (int v = 0; v < n; v++) {
                        if (u != v && !visited[v] && isConnected[u][v] == 1) {
                            visited[v] = true;
                            queue.add(v);
                        }
                    }
                }
                count++;
            }
        }

        return count;
    }
}
