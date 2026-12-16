class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];
        for(int i=1;i<n;i++) {
            prefixSum[i] = prefixSum[i-1] + nums[i];
        }

        long[] suffixSum = new long[n];
        suffixSum[n-1] = nums[n-1];
        for(int i=n-2;i>=0;i--) {
            suffixSum[i] = suffixSum[i+1] + nums[i];
        }

        int index = -1;
        long minAvg = Long.MAX_VALUE;

        for(int i=0;i<n;i++) {
            long leftSum = prefixSum[i];
            long rightSum = i+1 < n? suffixSum[i+1]: 0;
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
