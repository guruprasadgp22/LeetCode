class Solution {
    public int maxSum(int[] nums) {
        int min = Integer.MIN_VALUE;
        int[] arr = new int[101];
        for(int ele: nums) {
            min = Math.max(ele, min);
            if(ele > 0) {
                arr[ele] = 1;
            }
        }

        if(min < 0) {
            return min;
        }

        int sum = 0;
        for(int i=0;i<101;i++) {
            if(arr[i] == 1) {
                sum += i;
            }
        }

        return sum;
    }
}
