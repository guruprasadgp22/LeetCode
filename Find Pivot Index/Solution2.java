class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int ele : nums) {
            sum += ele;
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
