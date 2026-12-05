class Solution {
    public int[] sumZero(int n) {
        int i = 0;
        int j = n-1;
        int ele = 1;
        int[] res = new int[n];

        while(i < j) {
            res[i] = ele;
            res[j] = -ele;
            j--;
            i++;
            ele++;
        }

        return res;
    }
}
