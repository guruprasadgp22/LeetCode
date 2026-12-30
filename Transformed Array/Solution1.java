class Solution {
    public int[] constructTransformedArray(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        for(int i=0;i<n;i++) {
            int val = nums[i] % n;
            int idx = (val + i) % n;
            if(idx < 0) {
                idx += n;
            }

            res[i] = nums[idx];
        }

        return res;
    }
}
