class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] arr = new int[n];
        for (int[] x : bookings) {
            int left = x[0];
            int right = x[1];
            int val = x[2];
            arr[left-1] += val;
            if (right < n) {
                arr[right] += -val;
            }
        }

        for (int i = 1; i < n; i++) {
            arr[i] += arr[i - 1];
        }

        return arr;
    }
}
