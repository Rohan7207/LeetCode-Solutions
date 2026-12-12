class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        for (int n : nums) {
            long num = Math.abs((long) n);

            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num >= max2) {
                max2 = num;
            }
        }

        return max1 * max2 * 100000L;
    }
}


// T.C.: O(n)
// S.C.: O(1)


// Approach: Greedy + Two Largest Absolute Values

// Find the two largest absolute values in the array and multiply them by \(10^5\)

/*

*/

/*
    First I thought of removing four variables min1, min2, max1, max2

    - Handle zero case seperatley
    - If min1 * min2 is max/greater than max1 * max2, then I return min1 * min2 * 10 ^ 5 provided min1 * min2 > 0, if not handle negative cases, else use max1 * max2 and do same thing
    - But this approach has lot of cases to cover and handle every edge case, so I took a hint of seeing that this approach need more handling and don't know whether it is correct approach for this problem, So I took a hint of leetcode which says that the ans is always the product  of two maximum of array and 10 ^ 5, and when I dry run using this example then I thought why didn't I think of this approach. So, take two max(abs(nums)) and return max1 * max2 * 10 ^ 5;
*/