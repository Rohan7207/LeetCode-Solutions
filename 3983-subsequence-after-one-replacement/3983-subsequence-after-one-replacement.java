// Problem: Subsequence After One Replacement
// Link: https://leetcode.com/problems/subsequence-after-one-replacement/?envType=daily-question&envId=2026-12-11
// Difficulty: Medium

// Approach:
//
// 1. Create two arrays:
//    - left[i]: Earliest position in t AFTER matching s[0...i].
//    - right[i]: Latest position in t BEFORE matching s[i...n-1].
//
// 2. Calculate left[] using forward traversal.
//    Greedily match each character of s from left to right in t.
//    Store j + 1 because we want the position immediately after
//    the matched character.
//
//    If a character cannot be matched, stop the traversal.
//    Unprocessed positions retain the sentinel value m.
//
// 3. Calculate right[] using backward traversal.
//    Greedily match each character of s from right to left in t.
//    Store j - 1 because we want the position immediately before
//    the matched character.
//
//    If a character cannot be matched, stop the traversal.
//    Unprocessed positions retain the sentinel value -1.
//
// 4. Try every index i as the position where we can replace a character.
//
// 5. Calculate:
//    - leftFree: Earliest available position after matching the prefix.
//    - rightFree: Latest available position before matching the suffix.
//
// 6. If leftFree <= rightFree, at least one position is available
//    for the replaced character.
//
// 7. If any index satisfies this condition, return true.
//    Otherwise, return false.

// T.C.: O(n + m)
// S.C.: O(n)


class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        Arrays.fill(left, m);

        int[] right = new int[n];
        Arrays.fill(right, -1);

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                break;
            }

            left[i] = j + 1;
            j++;
        }

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j > 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j == 0) {
                break;
            }

            right[i] = j - 1;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int leftFree = (i == 0 ? 0 : left[i - 1]);
            int rightFree = (i == n - 1 ? m - 1 : right[i + 1]);

            if (leftFree <= rightFree) {
                return true;
            }
        }

        return false;
    }
}
