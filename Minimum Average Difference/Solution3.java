class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for(int i=0;i<n;i++) {
            sum += nums[i];
        }

        int index = -1;
        long minAvg = Long.MAX_VALUE;
        long currentSum = 0;
        for(int i=0;i<n;i++) {
            currentSum += nums[i];
            long leftSum = currentSum;
            long rightSum = sum - currentSum;
            long leftAvg = leftSum/(i+1);
            long rightAvg = n-i-1 == 0? 0: rightSum/(n-i-1);

            long avgDiff = Math.abs(rightAvg - leftAvg);
            if(avgDiff < minAvg) {
                minAvg = avgDiff;
                index = i;
            }
        }

        return index;
    }
}
