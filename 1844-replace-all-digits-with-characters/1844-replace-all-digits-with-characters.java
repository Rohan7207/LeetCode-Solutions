// Problem: Replace All Digits with Characters
// Link: https://leetcode.com/problems/replace-all-digits-with-characters/?envType=daily-question&envId=2026-12-11
// Difficulty: Easy

// Approach:
//
// 1. Convert the input string into a character array so that
//    we can modify individual characters.
//
// 2. Traverse the array starting from index 1.
//    Increment i by 2 because digits appear at odd indices.
//
// 3. For every digit at index i:
//    - Get the previous character: st[i - 1].
//    - Convert the digit character into its numeric value
//      by subtracting '0'.
//    - Add the numeric value to the previous character.
//
// 4. Convert the resulting character array back into a string.

// T.C.: O(n)
// S.C.: O(n) for the character array.


class Solution {
    public String replaceDigits(String s) {
        char[] st = s.toCharArray();
        int n = st.length;

        for (int i = 1; i < n; i += 2) {
            st[i] = (char) (st[i - 1] + st[i] - '0');
        }

        return new String(st);
    }
}
