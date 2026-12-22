// Problem: Minimum Deletions for At Most K Distinct Characters
// Link: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/?envType=daily-question&envId=2026-12-22
// Difficulty: Easy

// Approach:
// 1. Create a frequency array of size 26 to count occurrences
//    of each lowercase English character.
//
// 2. Count the number of distinct characters (non-zero frequencies).
//
// 3. If distinct <= k, no deletion is required.
//
// 4. Otherwise, we need to remove distinct - k characters.
//
// 5. Greedily find the character having the minimum non-zero
//    frequency because deleting it requires the fewest operations.
//
// 6. Add its frequency to minDeletions and set its frequency
//    to zero to mark it as removed.
//
// 7. Repeat until the number of distinct characters becomes k.
//
// 8. Return the total number of deletions.

// T.C: O(n + 26 * 26) = O(n), since the alphabet size is fixed.
// S.C: O(26) = O(1).


class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int minDeletions = 0;
        while (distinct > k) {
            int min = Integer.MAX_VALUE;
            int minIdx = -1;

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 && freq[i] < min) {
                    min = freq[i];
                    minIdx = i;
                }
            }

            minDeletions += freq[minIdx];
            freq[minIdx] = 0;
            distinct--;
        }

        return minDeletions;
    }
}
