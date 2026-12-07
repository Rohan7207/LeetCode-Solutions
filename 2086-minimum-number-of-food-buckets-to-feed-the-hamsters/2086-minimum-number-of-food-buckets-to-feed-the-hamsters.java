// Problem: Minimum Number of Food Buckets to Feed the Hamsters
// Link: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/?envType=daily-question&envId=2026-12-06
// Difficulty: Medium

// Approach:
//
// 1. Convert the input string into a character array so that
//    we can mark bucket positions directly.
//
// 2. Traverse the array from left to right.
//
// 3. For every hamster ('H'):
//    - First check whether its left position already contains
//      a bucket ('B'). If yes, it is already fed, so skip it.
//
// 4. If it is not already fed:
//    - Prefer placing a bucket on its right if that position is empty.
//    - Otherwise, place a bucket on its left if that position is empty.
//
// 5. Mark the bucket position as 'B' and increment the count.
//
// 6. If neither side has an empty position, return -1 because
//    the current hamster cannot be fed.
//
// 7. After processing all hamsters, return the bucket count.

// Time Complexity: O(n)
// - We traverse the string once.
// - Each position requires constant-time checks and updates.
//
// Space Complexity: O(n)
// - The character array stores a mutable copy of the input.


class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] s = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (s[i] == 'H') {
                // Already fed
                if (i > 0 && s[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing bucket on the right
                if (i < n - 1 && s[i + 1] == '.') {
                    s[i + 1] = 'B';
                    count++;
                }

                // Otherwise place bucket on the left
                else if (i > 0 && s[i - 1] == '.') {
                    s[i - 1] = 'B';
                    count++;
                }

                // Cannot feed this hamster
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
