// Problem: Increasing Triplet Subsequence
// Link: https://leetcode.com/problems/increasing-triplet-subsequence/
// Difficulty: Medium

// Approach:
//
// 1. We need to determine whether there exist three indices i, j, k
//    such that i < j < k and nums[i] < nums[j] < nums[k].
//
// 2. Instead of checking every possible triplet (O(n^3)),
//    maintain two variables:
//
//       min     -> Smallest value encountered so far.
//       secMin  -> Smallest possible second element of an increasing
//                  triplet.
//
// 3. Traverse the array:
//
//    a. If n <= min:
//       Update min = n.
//       We found a smaller or equal first element.
//
//    b. Else if n <= secMin:
//       Update secMin = n.
//       We found a better candidate for the second element.
//
//    c. Else:
//       n is greater than both min and secMin.
//       Therefore, min < secMin < n.
//       An increasing triplet exists, so return true.
//
// 4. If traversal finishes without finding such a value,
//    return false.

// T.C: O(n) - One traversal.
// S.C: O(1) - Only two variables are maintained.


class Solution {
    public boolean increasingTriplet(int[] nums) {
        int min = Integer.MAX_VALUE;
        int secMin = Integer.MAX_VALUE;

        for (int n : nums) {
            if (n <= min) {
                min = n;
            } else if (n <= secMin) {
                secMin = n;
            } else {
                return true;
            }
        }

        return false;
    }
}
