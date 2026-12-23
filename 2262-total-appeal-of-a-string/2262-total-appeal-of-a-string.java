// Problem: Total Appeal of A String
// Link: https://leetcode.com/problems/total-appeal-of-a-string/description/?envType=daily-question&envId=2026-12-23
// Difficulty: Hard

// Approach:
// 1. Appeal of a string is the number of distinct characters
//    present in that string.
//
// 2. We need to calculate the sum of appeals of all substrings.
//
// 3. Instead of generating every substring, calculate the
//    contribution of each character occurrence.
//
// 4. Maintain lastSeen[26] to store the previous occurrence
//    of every character. Initialize all positions to -1.
//
// 5. For the character at index i:
//
//    leftStart = i - lastSeen[idx]
//    rightEnd  = n - i
//
// 6. leftStart represents the number of possible starting
//    positions for substrings where this occurrence is the
//    first occurrence of that character.
//
// 7. rightEnd represents the number of possible ending
//    positions.
//
// 8. Multiply both choices to get the number of substrings
//    contributed by this occurrence.
//
// 9. Add its contribution to the answer and update lastSeen.
//
// 10. Return the total contribution.

// T.C: O(n) - One traversal of the string.
// S.C: O(26) = O(1) - Fixed-size lastSeen array.


class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long res = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';

            int leftStart = i - lastSeen[idx];
            int rightEnd = n - i;

            res += 1L * leftStart * rightEnd;

            lastSeen[idx] = i;
        }

        return res;
    }
}
