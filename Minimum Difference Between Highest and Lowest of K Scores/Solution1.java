class Solution {
    public int minimumDifference(int[] nums, int k) {
        int minDiff = Integer.MAX_VALUE;
        Arrays.sort(nums);
        for(int i=0;i<=nums.length-k;i++) {
            minDiff = Math.min(minDiff, Math.abs(nums[i] - nums[i+k-1]));
        }

        return minDiff;
    }
}
