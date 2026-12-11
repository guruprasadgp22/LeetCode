class Solution {
    public int totalMoney(int n) {
        int total = 0;
        int money = 1;

        while(n > 0) {
            int start = money;
            for(int i=0;i<Math.min(7, n);i++) {
                total += start;
                start++;
            }

            money++;
            n -= 7;
        }

        return total;
    }
}
