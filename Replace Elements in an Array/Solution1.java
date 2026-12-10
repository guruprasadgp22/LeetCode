class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            map.put(nums[i], i);
        }

        for(int[] x: operations) {
            int num = x[0];
            int idx = map.get(num);
            nums[idx] = x[1];
            map.put(x[1], idx);
        }
        return nums;
    }
}
