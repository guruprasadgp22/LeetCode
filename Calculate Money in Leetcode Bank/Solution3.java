class Solution {
    public int totalMoney(int n) {
        int completeWeek = n / 7;
        int remainingWeek = n % 7;
        int total = completeWeek * (56 + (completeWeek - 1) * 7) / 2;
        total += remainingWeek * (1 + completeWeek + 1 + completeWeek + remainingWeek - 1) / 2;
        return total;
    }
}
