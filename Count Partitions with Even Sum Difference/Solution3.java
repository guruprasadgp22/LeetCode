class Solution {
    public int countPartitions(int[] nums) {
        int n = nums.length;
        int even = 0;

        int leftSum[] = new int[n];
        leftSum[0] = nums[0];
        for(int i=1;i<n;i++) {
            leftSum[i] = leftSum[i-1] + nums[i];
        }

        for(int i=0;i<n-1;i++) {
            int rightSum = leftSum[n-1] - leftSum[i];
            if((leftSum[i] - rightSum) % 2 == 0) {
                even++;
            }
        }

        return even;
    }
}
