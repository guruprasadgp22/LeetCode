class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int i = 0;
        int result = 1;
        int prev = 0;

        while (i < n) {
            int j = i;

            while (j + 1 < n && nums[j] <= nums[j + 1]) {
                j++;
            }

            int len = j - i + 1;
            result = Math.max(result, Math.min(n, len + 1));
            boolean changeLeft = i - 2 >= 0 ? nums[i - 2] <= nums[i] : false;
            boolean changeCurr = i - 1 >= 0 && i + 1 < n ? nums[i - 1] <= nums[i + 1] : false;
            if (changeLeft || changeCurr) {
                result = Math.max(result, len + prev);
            }
            prev = len;
            i = j + 1;
        }

        return result;
    }
}
