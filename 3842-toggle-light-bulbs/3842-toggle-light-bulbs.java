// Problem: Toggle Light Bulbs
// Link: https://leetcode.com/problems/toggle-light-bulbs/?envType=daily-question&envId=2026-12-26
// Difficulty: Easy

// Approach:
//
// 1. Create a boolean array of size 101 to represent the
//    ON/OFF state of bulbs numbered from 1 to 100.
//
// 2. Initially, all bulbs are OFF (false).
//
// 3. Traverse the given bulbs list.
//    For every bulb number b, toggle its state:
//
//    on[b] = !on[b]
//
// 4. If a bulb appears an odd number of times, it remains ON.
//    If it appears an even number of times, it remains OFF.
//
// 5. Traverse the boolean array from index 1 to 100.
//
// 6. Add the bulb numbers whose state is true to the result.
//    This also ensures the result is in ascending order.
//
// 7. Return the result.

// T.C.: O(m + 100) = O(m), where m is bulbs.size().
// S.C.: O(100) = O(1), excluding the output list.


class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];

        for (int b : bulbs) {
            on[b] = !on[b];
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 1; i < 101; i++) {
            if (on[i]) {
                res.add(i);
            }
        }

        return res;
    }
}
