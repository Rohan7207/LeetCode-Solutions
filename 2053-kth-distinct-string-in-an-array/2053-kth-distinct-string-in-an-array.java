// Problem: Kth Distinct String in an Array
// Link: https://leetcode.com/problems/kth-distinct-string-in-an-array/?envType=daily-question&envId=2026-12-30
// Difficulty: Easy

// Approach:
//
// 1. Use a HashMap to calculate the frequency of every string.
//
// 2. Traverse the array again in its original order.
//
// 3. If a string has frequency 1, it is distinct.
//
// 4. Decrement k whenever we encounter a distinct string.
//
// 5. When k becomes 0, return the current string.
//
// 6. If we finish traversing without finding the kth
//    distinct string, return an empty string.

// T.C. : O(n) average
// S.C. : O(n)


class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;
            }

            if (k == 0) {
                return s;
            }
        }

        return "";
    }
}
