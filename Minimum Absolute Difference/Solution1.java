class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        int minDiff = Integer.MAX_VALUE;
        List<List<Integer>> res = new ArrayList<>();
        for(int i=1;i<arr.length;i++) {
            if(arr[i] - arr[i-1] < minDiff) {
                minDiff = arr[i] - arr[i-1];
                res.clear();
            }

            if(arr[i] - arr[i-1] == minDiff) {
                List<Integer> ans = new ArrayList<>();
                ans.add(arr[i-1]);
                ans.add(arr[i]);
                res.add(ans);
            }
        }

        return res;
    }
}
