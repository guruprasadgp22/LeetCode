class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int i = n -1;
        while(i >= 0 && digits[i] == 9) {
            digits[i] = 0;
            i--;
        }

        if(i == -1) {
            int[] arr = new int[n+1];
            arr[0] = 1;
            return arr;
        }

        digits[i] += 1;
        return digits;
    }
}
