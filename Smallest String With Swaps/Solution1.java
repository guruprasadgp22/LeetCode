class Solution {
    int[] parent;
    int[] rank;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for(int i=0;i<n;i++) {
            parent[i] = i;
        }
        rank = new int[n];

        for(List<Integer> ls: pairs) {
            int u = ls.get(0);
            int v = ls.get(1);
            union(u, v);
        }

        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for(int i=0;i<n;i++) {
            int parentI = find(i);
            map.computeIfAbsent(parentI, k -> new ArrayList<>()).add(i);
        }
        StringBuilder sb = new StringBuilder(s);
        for(Map.Entry<Integer, List<Integer>> entry: map.entrySet()) {
            List<Integer> value = entry.getValue();

            int i = 0;
            char[] arr = new char[value.size()];
            for(int ele: value) {
                arr[i++] = sb.charAt(ele);
            }

            Arrays.sort(arr);
            i = 0;
            for(int ele: value) {
                sb.setCharAt(ele, arr[i++]);
            }
        }

        return sb.toString();
    }

    private int find(int x) {
        if(x == parent[x]) {
            return x;
        }

        return find(parent[x]);
    }

    private void union(int u, int v) {
        int parentU = find(u);
        int parentV = find(v);

        if(parentU == parentV) {
            return;
        }

        if(rank[parentU] == rank[parentV]) {
            rank[parentU]++;
            parent[parentV] = parentU;
        } else if(rank[parentU] > rank[parentV]) {
            parent[parentV] = parentU;
        } else {
            parent[parentU] = parentV; 
        }
    }
}
