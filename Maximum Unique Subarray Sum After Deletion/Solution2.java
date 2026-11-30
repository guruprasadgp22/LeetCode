class Solution {
    public int maxSum(int[] nums) {
        int min = Integer.MIN_VALUE;
        TreeSet<Integer> set = new TreeSet<>();
        for(int ele: nums) {
            min = Math.max(ele, min);
            if(ele > 0) {
                set.add(ele);
            }
        }

        if(min < 0) {
            return min;
        }

        int sum = 0;
        for(int ele: set) {
            sum += ele;
        }

        return sum;
    }
}
