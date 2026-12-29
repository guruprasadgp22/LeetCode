class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++) {
            adj.add(new ArrayList<>());
        }

        int[] inDegree = new int[numCourses];
        for(int[] x: prerequisites) {
            int u = x[0];
            int v = x[1];
            adj.get(u).add(v);
            inDegree[v]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<numCourses;i++) {
            if(inDegree[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0;
        int i = numCourses;
        int[] res = new int[numCourses];
        while(!queue.isEmpty()) {
            int u = queue.poll();
            res[--i] = u;
            for(int v: adj.get(u)) {
                inDegree[v]--;
                if(inDegree[v] == 0) {
                    queue.add(v);
                }
            }

            count++;
        }

        return count == numCourses? res: new int[]{};
    }
}
