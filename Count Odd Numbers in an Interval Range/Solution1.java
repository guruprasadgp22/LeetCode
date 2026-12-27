class Solution {
    public int countOdds(int low, int high) {
        int before = low / 2;
        int after = (high + 1) / 2;
        return after - before;
    }
}
