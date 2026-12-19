// Problem: Check If String is a Prefix of Array
// Link: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/?envType=daily-question&envId=2026-12-19
// Difficulty: Easy

// Approach:
// 1. Traverse the words array from left to right, maintaining an index
//    that represents how many characters of s have been matched.
// 2. For every word, check whether it matches s starting from the
//    current index using startsWith(word, idx).
// 3. If the word does not match, return false because the concatenation
//    can no longer be a prefix of s.
// 4. If it matches, increase idx by the length of the current word.
// 5. If idx becomes equal to s.length(), all characters of s have been
//    matched exactly, so return true.
// 6. If all words are exhausted without matching the entire string,
//    return false.

// T.C: O(n + total characters in words), where n is s.length().
// S.C: O(1) auxiliary space.


class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int idx = 0;

        for (String word : words) {
            if (!s.startsWith(word, idx)) {
                return false;
            }

            idx += word.length();

            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}
