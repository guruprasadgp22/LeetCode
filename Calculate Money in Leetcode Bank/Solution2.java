class Solution {
    public int totalMoney(int n) {
        int completeWeek = n/7;
        int remainingWeek = n % 7;
        int total = completeWeek * (56 + (completeWeek - 1) *7)/2;

        for(int i=0;i<remainingWeek;i++) {
            total += ++completeWeek;
        }

        return total;
    }
}
