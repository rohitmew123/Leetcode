
class Solution {

    long ab, bc, ac, abc;

    static final long LIMIT = 2_000_000_000L;

    long gcd(long a, long b) {

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    long lcm(long a, long b) {

        if (a > LIMIT || b > LIMIT) {
            return LIMIT + 1;
        }

        long x = a / gcd(a, b);

        if (x > LIMIT / b) {
            return LIMIT + 1;
        }

        return x * b;
    }

    long countUglyNumbers(long n, long a, long b, long c) {

        long count = n / a + n / b + n / c;

        count -= n / ab;
        count -= n / bc;
        count -= n / ac;

        count += n / abc;

        return count;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);

        long left = 1;
        long right = LIMIT;

        long result = LIMIT;

        while (left <= right) {

            long mid = left + (right - left) / 2;

            if (countUglyNumbers(mid, a, b, c) >= n) {

                result = mid;
                right = mid - 1;

            } else {

                left = mid + 1;
            }
        }

        return (int) result;
    }
}
