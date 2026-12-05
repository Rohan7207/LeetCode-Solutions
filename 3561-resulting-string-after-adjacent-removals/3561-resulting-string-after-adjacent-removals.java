// Problem: Resulting String After Adjacent Removals
// Link: https://leetcode.com/problems/resulting-string-after-adjacent-removals/?envType=daily-question&envId=2026-12-05
// Difficulty: Medium

// Approach: Stack Simulation using StringBuilder
//
// 1. Create a StringBuilder to maintain the resulting string.
//    It acts like a stack.
//
// 2. Traverse the input string character by character.
//
// 3. For every character:
//    - If the StringBuilder is empty, append the character.
//    - Otherwise, compare the current character with the
//      last character in the StringBuilder.
//
// 4. Calculate the absolute difference between both characters.
//
// 5. If the difference is 1 or 25:
//    - Both characters are consecutive alphabetically.
//    - Difference 25 handles the circular pair 'a' and 'z'.
//    - Remove the previous character from the StringBuilder.
//    - Skip appending the current character.
//
// 6. Otherwise, append the current character.
//
// 7. Return the StringBuilder as the resulting string.

// Time Complexity: O(n)
// - Each character is processed once.
// - Each append and last-character deletion takes O(1).
//
// Space Complexity: O(n)
// - StringBuilder can store at most n characters.


class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (sb.length() != 0) {
                int prevIdx = sb.length() - 1;
                int diff = Math.abs(sb.charAt(prevIdx) - ch);

                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(prevIdx);
                    continue;
                }
            }

            sb.append(ch);
        }

        return sb.toString();
    }
}
