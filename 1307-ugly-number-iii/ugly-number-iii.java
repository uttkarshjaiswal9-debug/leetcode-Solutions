class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1, r = 2000000000L;
        long ab = lcm(a, b), ac = lcm(a, c), bc = lcm(b, c);
        long abc = lcm(ab, c);

        while (l < r) {
            long m = l + (r - l) / 2;
            long count = m / a + m / b + m / c
                       - m / ab - m / ac - m / bc + m / abc;

            if (count >= n) r = m;
            else l = m + 1;
        }
        return (int) l;
    }

    long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}