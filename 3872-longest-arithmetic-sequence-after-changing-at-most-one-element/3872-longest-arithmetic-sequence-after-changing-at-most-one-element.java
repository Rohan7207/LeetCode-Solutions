// Problem: Longest Arithmetic Sequnece After Changing At Most One Element
// Link: https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/?envType=daily-question&envId=2026-12-17
// Difficulty: Medium

// Approach:
// 1. Traverse the array and find existing arithmetic subarrays by checking
//    whether consecutive differences are equal.
// 2. Since we can change at most one element, we can extend an existing
//    arithmetic subarray by one element. Update the answer using len + 1.
// 3. Next, consider each index i as the element to be replaced.
// 4. Calculate the required common difference using its neighbors:
//       diff = (nums[i + 1] - nums[i - 1]) / 2
// 5. If the difference between the neighbors is odd, skip this position
//    because the replacement must be an integer.
// 6. If nums[i] already has the required value, skip it because the
//    existing AP is handled by the first traversal.
// 7. Expand left and right from i while consecutive differences match
//    the calculated common difference.
// 8. Combine both portions and the replaced element:
//       length = left + 1 + right
// 9. Return the maximum length obtained.

// T.C: O(n^2) - For every index, we may traverse left and right.
// S.C: O(1) - Only constant extra variables are used.


class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int res = 3;
        int len = 2;

        // Exploring +1 cases in existing AP Subarrays
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                len++;
            } else {
                len = 2;
            }

            res = Math.max(res, Math.min(n, len + 1));
        }

        // Explore merging scenarios.
        for (int i = 1; i + 1 < n; i++) {
            int diff = nums[i + 1] - nums[i - 1];

            // Skip odd diff, bcz we can't replace it with any integer to make it AP
            if (diff % 2 != 0) {
                continue;
            }

            int d = diff / 2;

            // Skip if replacing element is already present at that pos.
            if (nums[i] == nums[i - 1] + d) {
                continue;
            }

            // Explore left part which follows AP with d as common difference
            int left = 1;
            for (int j = i - 1; j >= 1; j--) {
                if (nums[j] - nums[j - 1] == d) {
                    left++;
                } else {
                    break;
                }
            }

            // Explore right part which follows AP with d as common difference
            int right = 1;
            for (int j = i + 1; j + 1 < n; j++) {
                if (nums[j + 1] - nums[j] == d) {
                    right++;
                } else {
                    break;
                }
            }

            res = Math.max(res, left + 1 + right);
        }

        return res;
    }
}
