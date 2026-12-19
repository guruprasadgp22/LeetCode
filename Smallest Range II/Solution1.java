class Solution {
    public int smallestRangeII(int[] nums, int k) {
        Arrays.sort(nums);

        int min = nums[0];
        int max = nums[nums.length-1];
        int res = max - min;

        for(int i=1;i<nums.length;i++) {
            int minEle = Math.min(min + k, nums[i] - k);
            int maxEle = Math.max(max - k, nums[i-1] + k);
            res = Math.min(maxEle - minEle, res);
        }

        return res;
    }
}
