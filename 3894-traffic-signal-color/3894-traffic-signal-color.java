// Problem: Traffic Signal Color
// Link: https://leetcode.com/problems/traffic-signal-color/?envType=daily-question&envId=2026-12-27
// Difficulty: Easy

// Approach:
// 1. Use conditional statements to determine the traffic signal
//    based on the given timer value.
//
// 2. If timer == 0, return "Green".
//
// 3. If timer == 30, return "Orange".
//
// 4. If timer is greater than 30 and less than or equal to 90,
//    return "Red".
//
// 5. For any other timer value, return "Invalid".

// T.C. : O(1)
// S.C. : O(1)


class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
}
