class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemsGraph = new ArrayList<>();
        int[] itemsIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemsGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[m];
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int v : beforeItems.get(i)) {
                itemsGraph.get(v).add(i);
                itemsIndegree[i]++;
                if (group[v] != group[i]) {
                    groupGraph.get(group[v]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        int[] itemOrder = topoSort(itemsGraph, itemsIndegree);
        int[] groupOrder = topoSort(groupGraph, groupIndegree);

        if(itemOrder.length == 0 || groupOrder.length == 0) {
            return new int[]{};
        }

        List<List<Integer>> groupsToItemsGraph = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupsToItemsGraph.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            int ele = group[item];
            groupsToItemsGraph.get(ele).add(item);
        }

        int[] res = new int[n];
        int i = 0;

        boolean isValidAn = false;
        for (int groupO : groupOrder) {
            for (int v : groupsToItemsGraph.get(groupO)) {
                res[i++] = v;
            }
        }
        return res;
    }

    private int[] topoSort(List<List<Integer>> adj, int[] inDegree) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        int[] res = new int[inDegree.length];
        int i = 0;

        while (!queue.isEmpty()) {
            int temp = queue.poll();
            res[i++] = temp;

            for (int v : adj.get(temp)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.add(v);
                }
            }
        }

        return i != adj.size() ? new int[] {} : res;
    }
}
