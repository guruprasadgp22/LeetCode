class Solution {
    public int countPartitions(int[] nums) {
        int n = nums.length;
        int even = 0;

        int sum = 0;
        for(int i=0;i<n;i++) {
            sum += nums[i];
        }
        int currentSum = 0;
        for(int i=0;i<n-1;i++) {
            currentSum += nums[i];
            int rightSum = sum - currentSum;
            if((currentSum - rightSum) % 2 == 0) {
                even++;
            }
        }

        return even;
    }
}
