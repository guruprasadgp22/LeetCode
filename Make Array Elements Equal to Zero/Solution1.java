class Solution {
    public int countValidSelections(int[] nums) {
        int n = nums.length;
        int res = 0;
        int count = 0;
        for (int ele : nums) {
            if (ele != 0) {
                count++;
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                res += check(nums, i, count, -1) ? 1 : 0;
                res += check(nums, i, count, 1) ? 1 : 0;
            }
        }

        return res;
    }

    private boolean check(int[] arr, int i, int count, int dir) {
        int j = i;
        int[] temp = arr.clone();

        while (j >= 0 && j < arr.length && count > 0) {
            if (temp[j] > 0) {
                temp[j]--;
                dir *= -1;

                if (temp[j] == 0) {
                    count--;
                }
            }
            j += dir;
        }

        return count == 0;
    }
}
