// Problem: Longest Non-Decreasing Subarray After Replacing at Most One Element
// Link: https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/?envType=daily-question&envId=2026-12-16
// Difficulty: Medium

// Approach:
//
// 1. Traverse the array and identify maximal non-decreasing subarrays.
//    A subarray is non-decreasing when nums[j] <= nums[j + 1].
//
// 2. Calculate the length of the current increasing segment:
//
//       currSubLen = j - i + 1
//
// 3. Consider extending the current segment by one element.
//    Since we can replace at most one element, we can always
//    make one adjacent element fit into the segment.
//
//    Update:
//
//       res = max(res, min(n, currSubLen + 1))
//
// 4. Try to merge the previous segment with the current segment
//    by replacing one of the two boundary elements.
//
//    Case 1: Change the left boundary element (nums[i - 1]).
//       Check whether nums[i - 2] <= nums[i].
//
//    Case 2: Change the current boundary element (nums[i]).
//       Check whether nums[i - 1] <= nums[i + 1].
//
// 5. If either condition is satisfied, both segments can be
//    connected using one replacement.
//
//    Update:
//
//       res = max(res, prevSubLen + currSubLen)
//
// 6. Move to the next segment:
//       prevSubLen = currSubLen
//       i = j + 1
//
// 7. Return the maximum length.

// T.C.: O(n)
// S.C.: O(1)


class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int i = 0;
        int prevSubLen = 0;
        int res = 1; // There can be atleast 1 length increasing subarray

        while (i < n) {
            // Find len of curr increasing subarray
            int j = i;
            while (j < n - 1 && nums[j] <= nums[j + 1]) {
                j++;
            }

            // Len of curr subarray
            int currSubLen = j - i + 1;

            // The best possible len for currSubLen is len + 1, bcz we can always replace any one element and handle case of full array has increasing subarray
            res = Math.max(res, Math.min(n, currSubLen + 1));

            // Explore the merging case.
            // Try to Change nums[i - 1] and Change nums[i].
            if (i >= 2) {
                boolean changeLeft = (nums[i - 2] <= nums[i]);

                boolean changeCurr = (i + 1 < n && nums[i - 1] <= nums[i + 1]);

                // If any case is possible we can merge two subarrays.
                if (changeLeft || changeCurr) {
                    res = Math.max(res, prevSubLen + currSubLen);
                }
            }

            // Move i to next subarray
            prevSubLen = currSubLen;
            i = j + 1;
        }

        return res;
    }
}
