// Problem: Subsequence After One Replacement
// Link: https://leetcode.com/problems/subsequence-after-one-replacement/?envType=daily-question&envId=2026-12-11
// Difficulty: Medium

// Approach:
//
// 1. Create two arrays:
//    - left[i]: Earliest index in t where s[0...i] can be matched.
//    - latest[i]: Latest index in t where s[i...n-1] can be matched.
//
// 2. Calculate left[] using forward traversal.
//    Greedily match each character of s from left to right in t.
//    If a character cannot be matched, keep its value as m.
//
// 3. Calculate latest[] using backward traversal.
//    Greedily match each character of s from right to left in t.
//    If a character cannot be matched, keep its value as -1.
//
// 4. Try every index i as the position where we can replace a character.
//
// 5. For each index:
//    - prefixEnd = left[i - 1]
//    - suffixStart = latest[i + 1]
//    - Handle boundaries using -1 and m.
//
// 6. Check whether the prefix and suffix are valid.
//    Also check whether at least one free position exists between them:
//
//       prefixEnd + 1 < suffixStart
//
// 7. If the condition is satisfied, return true.
//    If no index works, return false.

// T.C.: O(n + m)
// S.C.: O(n)


class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        Arrays.fill(left, m);

        int[] latest = new int[n];
        Arrays.fill(latest, -1);

        int j = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            while (j < m) {
                char tCh = t.charAt(j);

                if (ch == tCh) {
                    left[i] = j;
                    j++;
                    break;
                }

                j++;
            }
        }

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            while (j >= 0) {
                char tCh = t.charAt(j);

                if (ch == tCh) {
                    latest[i] = j;
                    j--;
                    break;
                }

                j--;
            }
        }

        for (int i = 0; i < n; i++) {
            int prefixEnd = (i == 0) ? -1 : left[i - 1];
            int suffixStart = (i == n - 1) ? m : latest[i + 1];

            boolean prefixValid = (i == 0 || prefixEnd != m);
            boolean suffixValid = (i == n - 1 || suffixStart != -1);

            if (prefixValid && suffixValid && prefixEnd + 1 < suffixStart) {
                return true;
            }
        }

        return false;
    }
}
