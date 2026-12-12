class Solution {
    public int countValidSelections(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int ele: nums) {
            sum += ele;
        }
        int res = 0;
        int currentSum = 0;
        for(int i=0;i<n;i++) {
            if(nums[i] == 0) {
                int leftSum = currentSum;
                int rightSum = sum - currentSum;
                if(leftSum == rightSum) {
                    res += 2;
                } else if(Math.abs(leftSum - rightSum) <= 1) {
                    res += 1;
                }
            }

            currentSum += nums[i];
        }

        return res;
    }
}
