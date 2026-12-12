class Solution {
    public long maxProduct(int[] nums) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int ele: nums) {
            if(Math.abs(ele) > first) {
                second = first;
                first = Math.abs(ele);
            } else if(Math.abs(ele) > second) {
                second = Math.abs(ele);
            }
        }

        return 1L * first * second * 100000L;
    }
}
