class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;
        int sum = nums[0];
        for(int i=1;i<n;i++) {
            sum += nums[i];
        }
        int currSum = 0;
        for(int i=0;i<n;i++) {
            int leftSum = currSum;
            currSum += nums[i];
            int rightSum = sum - currSum;
            if(leftSum == rightSum) {
                return i;
            }
        }

        return -1;
    }
}
