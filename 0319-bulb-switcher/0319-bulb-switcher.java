// Problem: Bulb Switcher
// Link: https://leetcode.com/problems/bulb-switcher/description/?envType=daily-question&envId=2026-12-24
// Difficulty: Medium

// Approach:
//
// 1. Initially, all bulbs are OFF.
//
// 2. A bulb numbered x is toggled once for every divisor of x.
//    For example, bulb 6 has divisors 1, 2, 3, 6,
//    so it gets toggled 4 times.
//
// 3. Divisors generally occur in pairs:
//    (d, x / d).
//    Therefore, most numbers have an even number of divisors.
//
// 4. A bulb remains ON only if it is toggled an odd number of times.
//
// 5. This happens only when x is a perfect square,
//    because its square-root divisor pairs with itself.
//
// 6. Therefore, the number of bulbs remaining ON is
//    the number of perfect squares less than or equal to n.
//
// 7. The number of perfect squares <= n is floor(sqrt(n)).
//
// 8. Return (int) Math.sqrt(n).

// T.C.: O(1)
// S.C.: O(1)

class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
