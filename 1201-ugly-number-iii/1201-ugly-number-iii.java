class Solution {
    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = lcm(A, B), bc = lcm(B, C), ac = lcm(A, C);
        long abc = lcm(ab, C);

        long lo = 1;
        long hi = Math.min(2_000_000_000L, (long) n * Math.min(a, Math.min(b, c)));

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long cnt = mid / A + mid / B + mid / C
                     - mid / ab - mid / bc - mid / ac
                     + mid / abc;
            if (cnt >= n) hi = mid;
            else lo = mid + 1;
        }
        return (int) lo;
    }
}