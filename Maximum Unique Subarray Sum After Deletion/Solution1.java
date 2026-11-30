class Solution {
    public int maxSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        if(nums[n-1] < 0 || n == 1) {
            return nums[n-1];
        }

        if(n == 2 && nums[0] == nums[1]) {
            return nums[0];
        }

        int sum = 0;
        for(int i=n-1;i>0;i--) {
            if(nums[i] > 0 && nums[i-1] != nums[i]) {
                sum += nums[i];
            }
        }

        if(nums[0] > 0 && (nums[0] != nums[1] || nums[1] != nums[2])) {
            sum += nums[0];
        }

        return sum;
    }
}
