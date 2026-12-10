// Problem: Minimum Size Subarray Sum
// Link: https://leetcode.com/problems/minimum-size-subarray-sum/
// Difficulty: Medium

// Approach:
//
// 1. We need to find the minimum length of a contiguous subarray
//    whose sum is greater than or equal to target.
//
// 2. Use the Sliding Window technique with two pointers:
//       left  -> Starting index of the window.
//       right -> Ending index of the window.
//
// 3. Expand the window by moving right:
//       - Add nums[right] to the current sum.
//
// 4. Whenever sum >= target, we have found a valid window:
//
//       a. Update the minimum length:
//          res = Math.min(res, right - left + 1);
//
//       b. Try to make the window smaller by removing nums[left]
//          from the sum and incrementing left.
//
//       c. Continue shrinking while sum >= target.
//
// 5. Repeat until right reaches the end of the array.
//
// 6. If no valid subarray was found, return 0.
//    Otherwise, return the minimum length.

// T.C: O(n) - Both pointers traverse the array at most once.
// S.C: O(1) - Only a few variables are used.


class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int res = Integer.MAX_VALUE;

        int sum = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            sum += nums[right];

            while (sum >= target) {
                res = Math.min(res, right - left + 1);

                sum -= nums[left];
                left++;
            }
        }

        return res == Integer.MAX_VALUE ? 0 : res;
    }
}
