class Solution {
    public int smallestNumber(int n) {
        int noOfbit = (int)(Math.log(n)/Math.log(2)) + 1;
        return (1 << noOfbit) - 1;
    }
}
