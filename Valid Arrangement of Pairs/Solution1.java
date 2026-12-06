class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> inDegree = new HashMap<>();
        HashMap<Integer, Integer> outDegree = new HashMap<>();

        for (int[] x : pairs) {
            int u = x[0];
            int v = x[1];
            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
        }

        int startNode = pairs[0][0];
        for (int node : map.keySet()) {
            int in = inDegree.containsKey(node)? inDegree.get(node): 0;
            int out = outDegree.containsKey(node)? outDegree.get(node): 0;

            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        stack.add(startNode);
        int[] paths = new int[n + 1];
        int i = 0;

        while (!stack.isEmpty()) {
            int currNode = stack.peek();
            ArrayList<Integer> list = map.get(currNode);

            if (list != null && !list.isEmpty()) {
                int nextNode = map.get(currNode).removeLast();
                stack.add(nextNode);
            } else {
                paths[i++] = currNode;
                stack.pop();
            }
        }

        int j = 0;
        for(i=n;i>0;i--) {
            pairs[j][0] = paths[i];
            pairs[j][1] = paths[i-1];
            j++;
        }

        return pairs;
    }
}
