class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;
        long ans = -1;

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (countUgly(mid, a, b, c, ab, bc, ac, abc) >= n) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) ans;
    }

    long gcd(long n1, long n2) {
        while (n2 != 0) {
            long temp = n2;
            n2 = n1 % n2;
            n1 = temp;
        }
        return n1;
    }

    long lcm(long n1, long n2) {
        return (n1 / gcd(n1, n2)) * n2;
    }

    long countUgly(long n, int a, int b, int c, long ab, long bc, long ac, long abc) {

        long count = n / a + n / b + n / c;

        count -= n / ab;
        count -= n / bc;
        count -= n / ac;

        count += n / abc;

        return count;
    }
}