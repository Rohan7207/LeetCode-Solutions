// Problem: First Matching Character From Both Ends
// Link: https://leetcode.com/problems/first-matching-character-from-both-ends/?envType=daily-question&envId=2026-12-03
// Difficulty: Easy

// Approach: Two-Pointer Comparison (Symmetric Index Check)
//
// 1. Get the length of the string n.
//
// 2. Iterate through the string using index i from 0 to n - 1.
//
// 3. For every index i, compare:
//    - Character at the current index: s.charAt(i)
//    - Character at the mirrored index: s.charAt(n - i - 1)
//
// 4. If both characters match, return the current index i.
//    Since we iterate from left to right, this gives the first matching index.
//
// 5. If no matching pair is found, return -1.

// Time Complexity: O(n)
// - In the worst case, we examine all n characters.
//
// Space Complexity: O(1)
// - Only a fixed number of variables are used.


class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
