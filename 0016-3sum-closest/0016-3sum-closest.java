// Problem: 3Sum Closest
// Link: https://leetcode.com/problems/3sum-closest/?envType=problem-list-v2&envId=afmodowi
// Difficulty: Medium

// Approach:
//
// 1. Sort the array so that we can use the two-pointer technique
//    to efficiently find combinations.
//
// 2. Fix the first element using an outer loop (i).
//
// 3. Initialize two pointers:
//    left = i + 1
//    right = n - 1
//
// 4. Calculate the sum of the three selected elements:
//
//    sum = nums[i] + nums[left] + nums[right]
//
// 5. Compare the current sum with the target:
//
//    a. If sum < target:
//       Move left forward to increase the sum.
//
//    b. If sum > target:
//       Move right backward to decrease the sum.
//
//    c. If sum == target:
//       We found the exact answer, so return immediately.
//
// 6. Calculate the absolute difference between the current sum
//    and target. If it is smaller than minDiff, update both
//    minDiff and res.
//
// 7. Continue until all possible fixed elements and pointer
//    combinations have been considered.
//
// 8. Return res, which stores the closest sum.

// T.C.: O(n^2) + O(n log n) = O(n^2)
// S.C.: O(1) auxiliary space (excluding sorting implementation).


class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);

        int res = Integer.MAX_VALUE;
        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i < n - 1; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    return sum;
                }

                int diff = Math.abs(target - sum);

                if (diff < minDiff) {
                    minDiff = diff;
                    res = sum;
                }
            }
        }

        return res;
    }
}
