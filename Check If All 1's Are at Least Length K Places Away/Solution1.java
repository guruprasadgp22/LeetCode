class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int n = nums.length;
        int i = -(k + 1);
        int j = 0;

        while(j < n) {
            while(j < n && nums[j] == 0) {
                j++;
                if(j == n) {
                    return true;
                }
            }

            int len = j - i;
            if(len <= k) {
                return false;
            }
            i = j;
            j++;
        }

        return true;
    }
}
