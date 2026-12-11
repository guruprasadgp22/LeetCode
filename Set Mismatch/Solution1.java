class Solution {
    public int[] findErrorNums(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int ele: nums) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }
        int[] res = new int[2];
        int sum = 0;
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            sum += entry.getKey();
            if(entry.getValue() > 1) {
                res[0] = entry.getKey();
            }
        }
        int n = nums.length;
        res[1] = (n*(n+1)/2) - sum;
        return res;
    }
}
