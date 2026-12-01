class Solution {
    long aLCMb;
    long aLCMc;
    long bLCMc;
    long aLCMbLCMc;

    public int nthUglyNumber(int n, int a, int b, int c) {
        aLCMb = LCM(a * 1L, b * 1L);
        aLCMc = LCM(a * 1L, c * 1L);
        bLCMc = LCM(b * 1L, c * 1L);
        aLCMbLCMc = LCM(aLCMb, c * 1L);

        long low = 1;
        long high = 2000000000L;
        long res = 0;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (uglyNum(mid, a, b, c) >= n) {
                res = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) res;
    }

    private long uglyNum(long mid, int a, int b, int c) {
        long count = mid / a + mid / b + mid / c + mid / aLCMbLCMc;
        count -= (mid / aLCMb + mid / aLCMc + mid / bLCMc);
        return count;
    }

    private long GCD(long a, long b) {
        while (b != 0) {
            long t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    private long LCM(long a, long b) {
        return a / GCD(a, b) * b;
    }
}
