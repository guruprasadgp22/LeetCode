class Solution {
    public int[] sumZero(int n) {
        int i = 0;
        int j = 1;
        int[] res = new int[n];

        while(i+1 < n) {
            res[i] = j;
            res[i+1] = -j;
            j++;
            i+=2;
        }

        return res;
    }
}
