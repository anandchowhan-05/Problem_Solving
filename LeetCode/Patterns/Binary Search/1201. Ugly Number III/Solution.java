class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), bc = lcm(b, c), ac = lcm(a, c), abc = lcm(ab, c);
        long lo = 1, hi = 2_000_000_000;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (count(mid, a, b, c, ab, bc, ac, abc) >= n)
                hi = mid;
            else
                lo = mid + 1;
        }
        return (int) lo;
    }

    long count(long x, int a, int b, int c, long ab, long bc, long ac, long abc) {
        return x/a + x/b + x/c - x/ab - x/bc - x/ac + x/abc;
    }

    long lcm(long x, long y) { return x / gcd(x, y) * y; }
    long gcd(long x, long y) { return y == 0 ? x : gcd(y, x % y); }
}   