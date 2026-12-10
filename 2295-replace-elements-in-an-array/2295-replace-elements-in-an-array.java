// Problem: Replace Elements in an Array
// Link: https://leetcode.com/problems/replace-elements-in-an-array/?envType=daily-question&envId=2026-12-08
// Difficulty: Medium

// Approach:
//
// 1. We need to perform multiple replacement operations on the array.
//    Each operation replaces a value u with another value v.
//
// 2. A normal array search for u would take O(n) per operation.
//    To avoid repeated searching, maintain a HashMap.
//
// 3. Store each array element and its index in the HashMap:
//       Key   -> Array value
//       Value -> Index of that value
//
// 4. Process each operation [u, v]:
//    a. Get the index of u using map.get(u).
//    b. Update nums[idx] = v.
//    c. Remove the old mapping u -> idx.
//    d. Insert the new mapping v -> idx.
//
// 5. After all operations, return the modified array.

// T.C: O(n + m) average
//      n = nums.length
//      m = operations.length
//
// S.C: O(n) for the HashMap


class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) { 
            map.put(nums[i], i);
        }

        for (int[] operation : operations) { 
            int u = operation[0];
            int v = operation[1];

            int idx = map.get(u);

            nums[idx] = v;

            map.remove(u);
            map.put(v, idx);
        }

        return nums;
    }
}
