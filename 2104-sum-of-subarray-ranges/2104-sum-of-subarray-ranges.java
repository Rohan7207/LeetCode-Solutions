// Problem: Sum of Subarray Ranges
// Link: https://leetcode.com/problems/sum-of-subarray-ranges/?envType=daily-question&envId=2026-12-20
// Difficulty: Medium

// Approach:
// 1. The range of a subarray is:
//    Maximum - Minimum
//
// 2. Instead of generating every subarray and finding its
//    maximum and minimum, calculate:
//    Sum of all subarray maximums - Sum of all subarray minimums.
//
// 3. Use a monotonic increasing stack to calculate the
//    contribution of every element as a minimum.
//
// 4. Use a monotonic decreasing stack to calculate the
//    contribution of every element as a maximum.
//
// 5. For each element nums[i], calculate how many subarrays
//    consider it their minimum/maximum.
//
//    Contribution = nums[i] * leftChoices * rightChoices
//
//    leftChoices  = i - left[i]
//    rightChoices = right[i] - i
//
// 6. Sum all minimum contributions and maximum contributions.
//
// 7. Return:
//    sumSubArrayMax(nums) - sumSubArrayMin(nums)

// T.C: O(n) - Each index is pushed and popped at most once
// S.C: O(n) - Left, right arrays and stack


class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubArrayMax(nums) - sumSubArrayMin(nums);
    }

    private long sumSubArrayMin(int[] nums) {
        int n = nums.length;
        long res = 0;

        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> st = new Stack<>();

        // Previous Smaller on left
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next Smaller on right side
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            long contribution = (long) nums[i] * (i - left[i]) * (right[i] - i);

            res += contribution;
        }

        return res;
    }

    private long sumSubArrayMax(int[] nums) {
        int n = nums.length;
        long res = 0;

        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> st = new Stack<>();

        // Previous maximum on left side
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next maximum on right side
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            long contribution = (long) nums[i] * (i - left[i]) * (right[i] - i);

            res += contribution;
        }

        return res;
    }
}
