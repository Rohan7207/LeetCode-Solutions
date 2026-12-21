// Problem: Check if an Original String Exists Given Two Encoded Strings
// Link: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/?envType=daily-question&envId=2026-12-21
// Difficulty: Hard

// Approach:
// 1. We need to determine whether s1 and s2 can represent
//    the same decoded string.
//
// 2. A digit sequence can represent multiple possible numbers.
//    For example, "123" can be split as:
//    1 + 2 + 3 = 6
//    1 + 23 = 24
//    12 + 3 = 15
//    123 = 123
//
// 3. Use DFS with three states:
//    i    -> Current index in s1.
//    j    -> Current index in s2.
//    diff -> Difference between unmatched wildcard characters.
//
// 4. Interpret diff:
//    diff > 0: s1 has extra unmatched wildcard characters.
//    diff < 0: s2 has extra unmatched wildcard characters.
//    diff = 0: Both sides are balanced.
//
// 5. When we encounter digits in s1:
//    Generate every possible number using at most 3 digits.
//    Add that number to diff.
//
// 6. When we encounter digits in s2:
//    Generate every possible number using at most 3 digits.
//    Subtract that number from diff.
//
// 7. When diff > 0, consume a letter from s2.
//    When diff < 0, consume a letter from s1.
//    When diff == 0, both current characters must match.
//
// 8. Memoize (i, j, diff) to avoid solving the same state again.
//
// 9. Return true when both strings are completely processed
//    and diff == 0.

// T.C: O(m * n * D * 3) states/transitions, where D is the
//      number of reachable diff values.
// S.C: O(m * n * D) for memoization and recursion stack.


class Solution {

    private int m, n;
    private int[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        m = s1.length();
        n = s2.length();

        memo = new int[41][41][1999];

        for (int[][] grid : memo) {
            for (int[] row : grid) {
                Arrays.fill(row, -1);
            }
        }

        return solve(0, 0, 0, s1, s2);
    }

    private boolean solve(int i, int j, int diff, String s1, String s2) {
        // Base case: both strings are fully processed
        if (i == m && j == n) {
            return diff == 0;
        }

        if (memo[i][j][diff + 999] != -1) {
            return memo[i][j][diff + 999] == 1;
        }

        // Case: Digits in s1
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = (num * 10) + (s1.charAt(k) - '0');

                // Formed num till i, explore from k + 1
                if (solve(k + 1, j, diff + num, s1, s2)) {
                    memo[i][j][diff + 999] = 1;
                    return true;
                }
            }
        }

        // Case: Digit in s2
        if (j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = (num * 10) + (s2.charAt(k) - '0');

                // Formed num till j, explore from k + 1
                if (solve(i, k + 1, diff - num, s1, s2)) {
                    memo[i][j][diff + 999] = 1;
                    return true;
                }
            }
        }

        // Case: s1 has extra unmatched characters, consume a letter from s2
        if (diff > 0 && j < n && Character.isLetter(s2.charAt(j))) {
            if (solve(i, j + 1, diff - 1, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        // Case: s2 has extra unmatched characters, consume a letter from s1
        if (diff < 0 && i < m && Character.isLetter(s1.charAt(i))) {
            if (solve(i + 1, j, diff + 1, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        // Case: Both sides are balanced, character must match
        if (diff == 0 && i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
            if (solve(i + 1, j + 1, diff, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        memo[i][j][diff + 999] = 0;
        return false;
    }
}
