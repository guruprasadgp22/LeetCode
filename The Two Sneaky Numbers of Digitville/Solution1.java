class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int[] res = new int[2];
        int i = 0;
        for(int ele: nums) {
            if(set.contains(ele)) {
                res[i++] = ele;
            }
            set.add(ele);
        }

        return res;
    }
}
