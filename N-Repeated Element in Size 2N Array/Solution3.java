class Solution {
    public int repeatedNTimes(int[] nums) {
        int[] arr = new int[10001];
        for(int ele: nums) {
            if(arr[ele] == 1) {
                return ele;
            }
            arr[ele] = 1;
        }

        return -1;
    }
}
