// Problem: Largest Substring Between Two Equal Characters
// Link: https://leetcode.com/problems/largest-substring-between-two-equal-characters/
// Difficulty: Easy

// Approach:
//
// 1. Create an array of size 26 to store the first occurrence
//    of each lowercase English character.
//
// 2. Initialize the array with -1 to indicate that no
//    character has been encountered yet.
//
// 3. Traverse the string from left to right.
//
// 4. For every character:
//    - Calculate its index using s.charAt(i) - 'a'.
//
// 5. Check whether the character has appeared before.
//
//    Case 1: Character appeared before.
//       - Calculate the length between its first occurrence
//         and current occurrence.
//       - Update the maximum length.
//
//    Case 2: Character has not appeared before.
//       - Store its current index as its first occurrence.
//
// 6. Return the maximum length.

// T.C. : O(n)
// S.C. : O(26) = O(1)


class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        int res = -1;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';

            if (lastSeen[idx] != -1) {
                res = Math.max(res, i - lastSeen[idx] - 1);
            } else {
                lastSeen[idx] = i;
            }
        }

        return res;
    }
}
