// Problem: Bulb Switcher II
// Link: https://leetcode.com/problems/bulb-switcher-ii/?envType=daily-question&envId=2026-12-25
// Difficulty: Medium

// Approach:
//
// 1. Initially, all bulbs are ON. Each button press flips
//    a particular set of bulbs.
//
// 2. Pressing the same button twice cancels its effect.
//    Therefore, only the parity of the number of presses
//    matters.
//
// 3. Bulbs with identical button-effect combinations always
//    have identical final states.
//
// 4. Because the button patterns repeat, we only need to
//    consider at most three independent bulb positions.
//    Hence, there can be at most 2^3 = 8 reachable states.
//
// 5. Handle special cases:
//
//    a. presses == 0:
//       No button is pressed, so only the original state exists.
//
//    b. n == 1:
//       Only two possible states exist.
//
//    c. n == 2:
//       One press produces 3 states.
//       Two or more presses can produce all 4 states.
//
//    d. n >= 3:
//       One press  -> 4 possible states.
//       Two presses -> 7 possible states.
//       Three or more presses -> 8 possible states.
//
// 6. Return the answer using these observations.

// T.C.: O(1)
// S.C.: O(1)


class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) {
            return 1;
        }

        if (n == 1) {
            return 2;
        }

        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        if (presses == 1) {
            return 4;
        }

        if (presses == 2) {
            return 7;
        }

        return 8;
    }
}
