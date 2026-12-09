// Problem: Match Substring After Replacement
// Link: https://leetcode.com/problems/match-substring-after-replacement/?envType=daily-question&envId=2026-12-08
// Difficulty: Hard

// Approach:
//
// 1. We need to find whether `sub` can match any substring of `s`
//    having exactly the same length.
//
// 2. First, build a HashMap<Character, Set<Character>> to store
//    replacement mappings.
//    - Key: Original character from sub.
//    - Value: Characters that can replace it.
//
// 3. Try every possible starting index `i` in s.
//    Since the window length is m, iterate from 0 to n - m.
//
// 4. For each starting index, compare the characters of the window
//    with the corresponding characters of sub.
//
// 5. For every character pair:
//    - If both characters are equal, continue.
//    - Otherwise, check whether the character in s is an allowed
//      replacement for the character in sub.
//    - If neither condition is satisfied, this window is invalid.
//
// 6. If all m characters match, return true.
//
// 7. If no window matches, return false.

// T.C: O(k + (n - m + 1) * m)
//      k = number of mappings
//
// S.C: O(k) for storing the replacement mappings


class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> map = new HashMap<>();

        for (char[] mapping : mappings) {
            map.computeIfAbsent(mapping[0], k -> new HashSet<>()).add(mapping[1]);
        }

        for (int i = 0; i <= n - m; i++) {
            boolean flag = true;

            for (int j = 0; j < m; j++) {
                char sCh = s.charAt(i + j);
                char subCh = sub.charAt(j);

                if (sCh == subCh) {
                    continue;
                }

                if (!map.containsKey(subCh) || !map.get(subCh).contains(sCh)) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                return true;
            }
        }

        return false;
    }
}
