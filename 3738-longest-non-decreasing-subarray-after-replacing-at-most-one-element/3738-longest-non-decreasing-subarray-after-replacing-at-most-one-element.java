class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int i = 0;
        int prevSubLen = 0;
        int res = 1; // There can be atleast 1 length increasing subarray

        while(i < n) {
            // Find len of curr increasing subarray
            int j = i;
            while(j < n - 1 && nums[j] <= nums[j + 1]) {
                j++;
            }

            // Len of curr subarray
            int currSubLen = j - i + 1;

            // The best possible len for currSubLen is len + 1, bcz we can always replace any one element and handle case of full array has increasing subarray
            res = Math.max(res, Math.min(n, currSubLen + 1));

            // Explore the merging case.
            boolean changeLeft = false;
            boolean changeCurr = false;

            // Case 1: Change nums[i - 1].
            if(i >= 2) {
                changeLeft = nums[i - 2] <= nums[i];
            }

            // Case 2: Change nums[i]
            if(i > 0 && i + 1 < n) {
                changeCurr = nums[i - 1] <= nums[i + 1];
            }

            // If any case is possible we can merge two subarrays.
            if(changeLeft || changeCurr) {
                res = Math.max(res, prevSubLen + currSubLen);
            }

            // Move i to next subarray
            prevSubLen = currSubLen;
            i = j + 1;
        }

        return res;
    }
}

/*
    We need to return length of longest non-decreasing/increasing  subarray that can be obtained at most once replacement.

    Ex: nums = {1, 2, 3, 1, 2}

        * There are 2 non-decreaing subarrays
            - {1, 2, 3} is this final correct ans, no we can replace 1 as 4 and ans is 4 {1, 2, 3, 4}
            - {1, 2}, to increase count of length we can convert 3 to 1, whose length is 3 {1, 1, 2}

        ** What we have done is we removed the longest increaing subarray from the array and since we can replace return len + 1, if len < n or else n. 


    Another Ex: {1, 2, 3, 1, 2, 0, 1, 3}

        The increasing subarrays:
            {1, 2, 3} => {1, 2, 3, 3}
            {1, 2} => {1, 1, 2} or {1, 2, 2}
            {0, 1, 3} => {0, 0, 1, 3}

        ** Means this ensures that we can always increment one replacement in increasing subarrays, ans we increment in longest subarray available without replacement and increment it with 1, bcz we are allowed to do only one replacement. So to achieve this we can just normally iterate over array and keep the maximum longest increasing subarray seen in array and return len + 1(if < n).

        * But there could be another scenario possible,
            Ex: nums {1, 2, 6, 4, 5}

                The subarrays are:
                    {1, 2, 6} = 3 + 1 => 4
                    {4, 5} = 2 + 1 => 3

                * The max is 4 but we can achieve another optimal longest lent by converting 6 to 3 or 3 which gives total length of 5. Means we can merge two subarrays to get better answer.

    ** Exploring the Merge Operation between two subarrays:

        nums = {1, 2, 6, 4, 5}
    Consider i as    i-1 i

            ** Till now len = 3, when i = 3, there is dip bcz nums[i] < nums[i - 1] which is dip means there two values are culprits. We can change two values hoping the overall two merged subarrays will be increaing order, so we have to explore both possibilities.

            Case 1: Changing the nums[i - 1]
            To change value of nums[i - 1], we have to ensure that,
                - nums[i - 2] <= nums[i - 1] <= nums[i]
               curr      2                         4

               * There could be lot of possibilities to be added, like 2, 3, 4 which ensure increaing order,

            And there is another scenario like suppose instead of 4 there was 1 in that place then this condition would not work,
                - nums[i - 2] <= nums[i - 1] <= nums[i]
                    2           2               1

                *** So we have to ensure that nums[i - 2] <= nums[i] to make merge.

            Suppose nums = {1, 2, 6, 1, 5}
                * There is dip in nums[i - 1] = 6 and nums[i] = 1, but since nums[i - 2] <= nums[i] to make merge operation.

            Case 2 : Changing the nums[i],
                nums = {1, 2, 6, 4, 5}
                              i-1 i

                ** We can replace nums[i] when,
                    nums[i - 1] <= nums[i] <= nums[i + 1]
            
                    and we can find value for nums[i] when ***nums[i - 1] <= nums[i + 1], 6 < 5 here we can't place any value between 6 and 5 to merge this two subarrays. But we can replace nums[i - 1] which follows increaing order.

        Note: * If we  replace nums[i - 1] = x, make sure to check that nums[i - 2] <= nums[i] which ensures that we can find value to change and merge in this eqn nums[i - 2] <= nums[i - 1] <= nums[i]
        * If we replace nums[i] = x, make sure to check that nums[i - 1] <= nums[i + 1].
        * We can merge only two subarrays bcz we can make only one replacement, and while merging if it can be merged, then count will be value of i till where it follows increasing order.

            Ex:    nums = {1, 2, 6, 4, 5, 1, 2}

                * Dip at nums[2] < nums[3] => 6 < 4 we can replace 6 to 2 and total length is value of till in second subarray increaing order means till 5 that is len = 5. For this we maintain the two count of subarray,

                prevSubCount = 3
                currSubCount = 2  => 3 + 2 = 5

                And for next two subarray merge operation the prevSubCount = currSubCount and we will keep counting currSubCount till we find next subarray.

    Story Points:
        1. prevSubLen = 0
        2. i iterates in loop, i = 0,
        3.  while(i < n) {
                // Find first subarray count
                j = i;
                // Traverse in array until it is valid increasing subarray and move to next subarray by moving i to j + 1, and then calculate next subarray in above ex i = 3 and j = 4 currlen = 2 and we would maintain prevSubLen also.
                while(nums[j] <= nums[j + 1]) {
                    j++;
                }

                // Length of curr subarray
                int len = j - i + 1;

                // Now our best ans for now is len + 1, bcz we can always increment the subarray len.
                res = Math.max(res, len + 1);

            if(i >= 2)
                // Explore merging case.
                // Case 1: Change nums[i - 1]
                boolean changeLeft = nums[i - 2] <= nums[i]; // The condition to replace nums[i - 1], ans if this condition is met then it is guranteed that we can find a x value between nums[i - 2] and nums[i] and also apply safety check.

            if(i + 1 < n)
                // Case 2: Change nums[i]
                boolean changeCurr = nums[i - 1] <= nums[i + 1];  // The condition to replace nums[i]

                // If any case is true we can merge two subarrays,
                if(changeLeft || changeCurr) {
                    res = max(res, prevSubLen + currSubLen);
                }

                // Change prevlen to currlen and move i to j + 1,
                prevSubLen = currSubLen;
                i = j + 1;
            }

        // T.C = O(n) visiting each element twice with i and j pointer and S.C = O(1)
*/

/*
    public int longestSubarray(int[] nums) {
        // Brute force using two loops, not correct bcz doesn't handle negative values
        int n = nums.length;
        int max = -1;
        boolean flag = true;

        for(int i = 0; i < n; i++) {
            int count = 1;
            for(int j = i + 1; j < n; j++) {
                if(nums[j] >= nums[j - 1]) {
                    count++;
                } else {
                    if(flag) {
                        nums[j] = nums[j - 1] + 1;
                        count++;
                        flag = false;
                    } else {
                        break;
                    }
                }
            }

            max = Math.max(max, count);
        }

        return max;
    }
*/