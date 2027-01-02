class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        return solve(nums, right) - solve(nums, left-1);
    }

    private int solve(int[] nums, int x) {
        int i = 0;
        int n = nums.length;
        long res = 0;

        while(i < n) {
            int j = i;
            while(j < n && nums[j] <= x) {
                j++;
            }

            long len = j - i;
            long sum = len * (len + 1)/2;
            res += sum;
            i = ++j;
        }

        return (int) res;
    }
}
