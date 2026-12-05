class Solution {
    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int sum = 0;
        for(int ele: nums) {
            if(ele % 2 == 0) {
                sum += ele;
            }
        }

        int j = 0;
        int[] res = new int[queries.length];
        for(int[] x: queries) {
            int index = x[1];
            int val = x[0] + nums[index];

            if(val % 2 == 0) {
                sum += val;
            }

            if(nums[index] % 2 == 0) {
                sum -= nums[index];
            }
            res[j++] = sum;
            nums[index] = val;
        }

        return res;
    }
}
