class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int n = nums.length-2;
        int xor = 0;
        for(int ele: nums) {
            xor ^= ele;
        }

        for(int i=0;i<n;i++) {
            xor ^= i;
        }

        int seperator = Integer.numberOfTrailingZeros(xor);
        int mask = 1 << seperator;

        int G1 = 0;
        int G2 = 0;
        for(int ele: nums) {
            if((ele & mask) == 0) {
                G1 ^= ele;
            } else {
                G2 ^= ele;
            }
        }

        for(int i=0;i<n;i++) {
            if((i & mask) == 0) {
                G1 ^= i;
            } else {
                G2 ^= i;
            }
        }

        return new int[]{G1, G2};
    }
}
