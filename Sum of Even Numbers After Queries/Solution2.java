class Solution {
    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int[] res = new int[queries.length];
        int j = 0;
        for(int[] x: queries) {
            int index = x[1];
            int val = x[0];
            nums[index] += val;

            int sum = 0;
            for(int ele: nums) {
                sum += ele % 2 == 0? ele: 0;
            }

            res[j++] = sum;
        }

        return res;
    }
}
