// Problem: Minimum Lights to Illuminate a Road
// Link: https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/?envType=daily-question&envId=2026-12-28
// Difficulty: Medium

// Approach:
// 1. Use a difference array to efficiently track the coverage
//    provided by all existing lights.
//
// 2. For every position i where lights[i] > 0:
//    - Calculate the coverage interval [left, right].
//    - Increment diff[left] to mark the beginning of coverage.
//    - Decrement diff[right + 1] to mark the end of coverage,
//      if right + 1 is within bounds.
//
// 3. Traverse the difference array and maintain cumSum,
//    which represents the number of active lights covering
//    the current position.
//
// 4. If cumSum > 0, the current position is already illuminated.
//
// 5. If cumSum == 0, the current position is not illuminated.
//    Install a new light at this position.
//
// 6. The newly installed light covers the current position
//    and the next two positions, so update the coverage
//    accordingly using the difference array.
//
// 7. Return the total number of newly installed lights.

// T.C. : O(n)
// S.C. : O(n)


class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;

                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        int cumSum = 0;
        int res = 0;

        // On the fly on building cummulative sum, we are finding where to add bulbs
        for (int i = 0; i < n; i++) {
            cumSum += diff[i];

            if (cumSum == 0) {
                res++;

                cumSum = 1;

                int right = Math.min(n - 1, i + 2);

                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        return res;
    }
}
