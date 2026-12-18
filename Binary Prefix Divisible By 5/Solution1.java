class Solution {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        int num = 0;
        List<Boolean> res = new ArrayList<>();
        for(int ele: nums) {
            num = num * 2  + ele;
            res.add(num % 5 == 0);
            num = num % 5;
        }
        return res;
    }
}
