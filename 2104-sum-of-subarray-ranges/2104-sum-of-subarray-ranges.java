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

/*
    // Brute force which is O(n ^ 2) and O(1)
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;

        for (int i = 0; i < n; i++) {
            int max = nums[i];
            int min = nums[i];

            for (int j = i; j < n; j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                sum = sum + (long) (max - min);
            }
        }

        return sum;
    }
*/

/*
    nums = {1, 2, 3}
    Brute force is easy and find all subarrays and find max and min for all subarrays and calculate sum of max - min. => O(n ^ 2) and O(1) which is acceptable bcz constraints is only 10 ^ 3.

    But we asked in follow up to find a solution in O(n).

    Follow - up -> O(n)

        ** For each subarray we need find range that is max - min.
        subarray1 = (max1 - min1)
        subarray2 = (max2 - min2)
        subarray3 = (max3 - min3)
        subarray4 = (max4 - min4)
        .
        .

        sum = (max1 - min1) + (max2 - min2) + (max3 - min3)...

        which can be re-written as,
        sum = (max1 + max2 + max3 +...) - (min1 + min2 + min3 +...)
        sum = (sum of all subarray maximums) - (sum of all subarray minimums)
           (this is variation of problem 907)  (This problem is similar to problem leetcode 907)

        sumSubarrayMax(nums) - sumSubarrayMin(nums).

        Recap of sum of subarray minimums.

            ** We don't need to find minimum all subarrays just find the count of element that is part of minimum in all subarrays.

            Ex: nums = {0, 5, 2, 3, 8, 1, 6}

            For ele 2:
                Subarrays    Min
                {2}           2  
                {5, 2}        2
                {2, 3}        2
                {2, 3, 8}     2
                {5, 2, 3, 8}  2
                {5, 2, 3}     2

            * Means 2 is min element for 6 subarray, so instead of finding all those 6 subarrays just find its contribution and since we need sum of minimum, we can increase its count by 6 * 2, count * min.

            res += 2 * 6
            * And do it same for all remaining elements by using Monotic Stack, which can be done using simple math.
            * For ele 2, go in left till min 0, and on right till min 1

                For a subarray: there must be starting and ending point,
                    5, 2, 3, 8

                    5 can be starting point, 2 can be st point, but 3 and 8 cannot be st point bcz we must include min element in subarray.

                    5 cannot be end pt, 2, 3, 8 can be end point.

                    Total st points = 2 and end points = 3.
                        5       2
                        2       3
                                8

                        Subarrays: {5, 2}, {5, 2, 3}, {5, 2, 3, 8}, {2}, {2, 3}, {2, 3, 8} => 6
                         This can be done by mutiplying  2 * 3 = 6, st * end,

            **How can we remove total st and end points for an element
                - For ele 2, on left side min is 0, means on its left side till i all are st points, 5, 2 so search NextSmallerLeft = 0 (idx)
                            left points = i - NextSmallerLeft
                                        = 2 - 0
                                        = 2
                - On right side min is 1, means on its right side till min all are end points, so search NextSmallerRight = 5
                  right points = NextSmallerRight - i
                               = 5 - 2
                               = 3
                            
                    Total Subarray Contribution of ele 2 as min in subarrays = left points * right points
                        = 2 * 3 => 6

                Note: Remember this, contribution = arr[i] * (i - NSL) * (NSR - i)
                    ** NSL and NSR canbe retrived in O(1) time using Monotonic Stack.

*/