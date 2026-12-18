// Problem: Minimum Cost to Divide Array Into Subarrays
// Link: https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/?envType=daily-question&envId=2026-12-18
// Difficulty: Hard

// Approach:
// 1. Build prefix sums for nums and cost so that we can calculate
//    subarray sums in O(1) time.
// 2. Use bottom-up Dynamic Programming where dp[l] represents the
//    minimum cost required to divide the suffix nums[l..n-1].
// 3. The base case is dp[n] = 0 because no elements remain to be divided.
// 4. Iterate l from n-1 to 0. For each starting index, try every
//    possible ending index r to form the current subarray [l..r].
// 5. Calculate the sum of cost[l..r] using prefixCostSum.
// 6. Modify the original cost formula by distributing the k * i term
//    across all subarrays:
//
//       Original:
//       (prefixSum[r] + k * i) * costSum[l..r]
//
//       Modified contribution:
//       prefixSum[r] * costSum[l..r]
//       + k * costSum[l..n-1]
//
//    This works because every element's cost contributes to the k
//    term once for every subarray starting at or before that element.
// 7. Add the current subarray cost to dp[r+1] to get the total cost
//    of the remaining partition.
// 8. Take the minimum over all possible ending positions r and store
//    it in dp[l].
// 9. Return dp[0], which represents the minimum cost for the entire array.

// T.C: O(n^2) - For every starting index, we explore all possible ending indices.
// S.C: O(n) - Prefix sum arrays and the DP array.


class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] dp = new long[n + 1];

        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];

        long[] prefixCostSum = new long[n];
        prefixCostSum[0] = cost[0];

        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];

            prefixCostSum[i] = prefixCostSum[i - 1] + cost[i];
        }

        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {

            long best = Long.MAX_VALUE;

            long costBeforeStart = (l > 0) ? prefixCostSum[l - 1] : 0;
            long remainingCostSum = prefixCostSum[n - 1] - costBeforeStart; // Sum of cost[l..n-1] 

            for (int r = l; r < n; r++) {
                // Sum of cost[l..r]
                long subArrayCostSum = prefixCostSum[r] - costBeforeStart;

                // Total Cost = X + Y
                long currSubArraySum = (prefixSum[r] * subArrayCostSum) + (k * remainingCostSum);

                best = Math.min(best, currSubArraySum + dp[r + 1]);
            }

            dp[l] = best;
        }

        return dp[0];
    }
}
