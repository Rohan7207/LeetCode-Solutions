// Problem: Maximum Product of Three Elements After One Replacement
// Link: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/?envType=daily-question&envId=2026-12-12
// Difficulty: Medium

// Approach:
//
// 1. The problem allows choosing two elements and multiplying
//    their product by 10^5.
//
// 2. Initially, we might think we need four variables:
//    - Two smallest values (min1, min2).
//    - Two largest values (max1, max2).
//
// 3. This is because the maximum product of two numbers can come from:
//    - Two large positive numbers.
//    - Two large negative numbers (their product is positive).
//
// 4. Instead of handling these cases separately, observe that
//    the product of two numbers with the largest absolute values
//    gives the maximum possible product.
//
// 5. Traverse the array and maintain:
//    - max1: Largest absolute value.
//    - max2: Second-largest absolute value.
//
// 6. For every number:
//    - Convert it to its absolute value.
//    - If it is greater than max1, move max1 into max2.
//    - Otherwise, if it is greater than or equal to max2,
//      update max2.
//
// 7. Return max1 * max2 * 10^5.

// T.C.: O(n)
// S.C.: O(1)


class Solution {
    public long maxProduct(int[] nums) {
        long res = 0;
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

        res = max1 * max2 * 100000;

        return res;
    }
}
