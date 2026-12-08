// Problem: Minimum Average Difference
// Link: https://leetcode.com/problems/minimum-average-difference/?envType=daily-question&envId=2026-12-08
// Difficulty: Medium

// Approach:
//
// 1. Calculate the total sum of the array.
//    Use long to avoid integer overflow.
//
// 2. Traverse the array while maintaining a running leftSum.
//
// 3. At every index i:
//    - Add nums[i] to leftSum.
//    - Calculate leftAvg = leftSum / (i + 1).
//    - Calculate rightSum = totalSum - leftSum.
//
// 4. If i is the last index, the right subarray is empty.
//    According to the problem, its average is considered 0.
//
// 5. Otherwise, calculate:
//    rightAvg = rightSum / (n - i - 1).
//
// 6. Calculate the absolute difference between the two averages.
//
// 7. Maintain the minimum difference and its corresponding index.
//    Update only when diff < min, so ties retain the earliest index.
//
// 8. Return the index with the minimum average difference.

// Time Complexity: O(n)
// - One traversal calculates totalSum.
// - One traversal calculates averages and minimum difference.
//
// Space Complexity: O(1)
// - Only a fixed number of variables are used.


class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        int min = Integer.MAX_VALUE;
        int minIdx = 0;
        long leftSum = 0;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (totalSum - leftSum) / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                minIdx = i;
                min = (int) diff;
            }
        }

        return minIdx;
    }
}
