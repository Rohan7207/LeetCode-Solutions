// Problem: Ugly Number III
// Link: https://leetcode.com/problems/ugly-number-iii/?envType=daily-question&envId=2026-11-30
// Difficulty: Medium

// Approach: Binary Search on Answer + Inclusion-Exclusion
//
// 1. An ugly number is a positive integer divisible by
//    at least one of a, b, or c.
//
// 2. Instead of generating ugly numbers individually,
//    calculate how many ugly numbers exist up to a given x.
//
// 3. Use Inclusion-Exclusion to count them:
//
//    count = x/a + x/b + x/c
//            - x/lcm(a,b)
//            - x/lcm(a,c)
//            - x/lcm(b,c)
//            + x/lcm(a,b,c)
//
// 4. Calculate the required LCM values using GCD.
//
// 5. Apply Binary Search on the answer:
//    - If count >= n, we have at least n ugly numbers.
//      Store mid as a possible answer and search left.
//    - Otherwise, search right.
//
// 6. The smallest mid satisfying count >= n is the nth ugly number.

// Time Complexity: O(log M + log R)
// - LCM preprocessing takes O(log M) using GCD.
// - Binary search takes O(log R) iterations.
// - Each counting operation takes O(1).
//
// Space Complexity: O(1)
// - Uses only a fixed number of variables.
// - No additional data structures are used.


class Solution {

    private long ab, ac, bc, abc;
    private static final long LIMIT = 2_000_000_001L;

    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = getLCM(a, b);
        ac = getLCM(a, c);
        bc = getLCM(b, c);
        abc = getLCM(ab, c);

        long l = 1, r = 2_000_000_000L;
        long res = 2_000_000_000L;
        while (l <= r) {
            long mid = l + (r - l) / 2;

            if (countUglyNumbers(mid, a, b, c) >= n) {
                res = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return (int) res; 
    }

    private long countUglyNumbers(long n, long a, long b, long c) {
        long count = n / a + n / b + n / c;

        count -= n / ab;
        count -= n / ac;
        count -= n / bc;

        count += n / abc;

        return count;
    }

    private long getLCM(long a, long b) {
        long g = gcd(a, b);
        long x = a / g;

        if (x > LIMIT / b) {
            return LIMIT;
        }

        return x * b;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }

        return a;
    }
}
