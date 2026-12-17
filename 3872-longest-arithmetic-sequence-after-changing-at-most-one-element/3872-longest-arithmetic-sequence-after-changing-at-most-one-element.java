class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int res = 3;
        int len = 2;

        // Exploring +1 cases in existing AP Subarrays
        for(int i = 2; i < n; i++) {
            if(nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                len++;
            } else {
                len = 2;
            }

            res = Math.max(res, Math.min(n, len + 1));
        }

        // Explore merging scenarios.
        for(int i = 1; i + 1 < n; i++) {
            int diff = nums[i + 1] - nums[i - 1];

            // Skip odd diff, bcz we can't replace it with any integer to make it AP
            if(diff % 2 != 0) {
                continue;
            }

            int d = diff / 2;
            
            // Skip if replacing element is already present at that pos.
            if(nums[i] == nums[i - 1] + d) {
                continue;
            }

            // Explore left part which follows AP with d as common difference
            int left = 1;
            for(int j = i - 1; j >= 1; j--) {
                if(nums[j] - nums[j - 1] == d)  {
                    left++;
                } else {
                    break;
                }
            }

            // Explore right part which follows AP with d as common difference
            int right = 1;
            for(int j = i + 1; j + 1 < n; j++) {
                if(nums[j + 1] - nums[j] == d) {
                    right++;
                } else {
                    break;
                }
            }

            res = Math.max(res, left + 1 + right);
        }

        return res;
    }
}

/*
    We have to find longest length of arithmetic subarray by replacing at most one element once.
    ** It is similar to the problem 3738.

    Note: The two length subarray {1, 9} is always AP and we can make 2 + 1 len subarray always after one replacement. So the input array starts from 4 len.

    nums = {9, 7, 5, 10, 2}

        * For above ex, the subarray {9, 7, 5} is a AP subarray of len = 3, and we can always make it as len + 1 after replacement of element, bcz we can convert 10 to 3 to join 10 in curr subarray.

    ** AP subarray len  can be always increased by 1 len + 1 when we replacement is used. One corner case is that when full array is AP in that case we can't do len + 1, so we take min(n, len + 1);


    **Exploring all possible +1 existing AP Subarrays
        ** Can keep best res as 3 always bcz 2 + 1 => 3
        We can start len = 2, so start i at 2, bcz two len AP subarrays is always possible
      nums = {1, 2, 3, 8, 10, 12, 14, 20, 22, 24, 26}

        // We only explored existing +1 subarray.
        for(i = 2; i < n; i++) {
            // Check 3 can be part of prev AP Subarray
            if(nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                len++;
            } else {
                // Now at index 8 the above condition is checked of beeing part of AP which will be not bcz 8 - 3 != 3 - 2, so one AP subarray is done, now we have to move to next AP Subarray and reset len = 2, we don't need to move i to next subarray's 2nd position bcz 10 - 8 == 8 - 3 will be not met and naturally the len is reset in else block.

                len = 2;
            }

            // Now we have got len of curr AP subarray and we can always increment len + 1
            res = max(res, min(n, len + 1));
        }


    *** Can we merge two AP Subarrays

        Ex: nums = {2, 4, 6, 50, 10, 12}
    
            ** Now we have len of subarray {2, 4, 6} and {10, 12} it can be merged if we can replace 50 by another integer such that it should obey the common difference D of both left AP subarray and right AP subarray, and note that we also need to know total length of right AP subarray also.

            * If x = 50 can be replaced by obeying AP rule of L and R part then we would get L + R + 1 len AP Subarray.
            
            AP rules:
            ** nums[i] = nums[i - 1] + d; ..1
               nums[i + 1] = nums[i] + d; ..2

               Put 1 in 2
               nums[i + 1] = (nums[i - 1] + d) + d;
               nums[i + 1] - nums[i - 1] = 2d;

               d = nums[i + 1] - nums[i - 1] / 2;

        ** Lets test this above formula in above question,
        At idx = 3, x = 50
                d = nums[i + 1] - nums[i - 1] / 2;
                    10 - 6 / 2;
                d = 2;

            Now as we got common difference d that obeys both left and right part of x, now we can replace x by nums[i] = nums[i - 1] + d => 6, now we can merge two subarrays and get L + R + 1.

        * And when we replace the x by element which obeys both side, then only those three elements nums[i - 1], nums[i] and nums[i + 1] will be happy and follows AP subarray, but we need to check the len of left part and right part till it obeys common difference got from above formula.

       ** So our job is,
        - At each i, calculate d = nums[i + 1] - nums[i - 1] / d, and nums[i] can be replaced by nums[i - 1] + d.
        - Should check left part len which follows d and also right part and res = L + R + 1.

        ** Now lets see the scenario where we cannot merge
            nums = {1, 2, 3, 6, 7}

            Dry run and consider for now i at idx = 1.
            At i = 1, d = 3 - 1 / 2 => 1, means nums[i] = nums[i - 1] + 1 => 2 which is already present so we should replace this and skip and move to next.

            At i = 2,
                d = 6 - 2 / 2 => 2, nums[i] (3 can be replaced by) = 2 + 2 => 4, and 4 is not present means we can replace this and can get len as 3, {2, 4, 6}.

                * Now we need to check left and right part for AP of curr d, which is not possible in above ex, so it is not merging scenario so skip it.

            
        Another Ex: nums = {1, 2, 6, 7}

            At idx = 2,
                d = 7 - 2 / 2 => 5 / 2, but here 5 is odd which is not divisible and we have derived that nums[i + 1] - nums[i - 1] = 2d, means their substraction always gives the even no. so if odd is found skip it and merge is not possible, the hidden meaning is that we cannot put any integer at ele = 6 to make 2, x, 7 AP.

        Story to code:

        1. Explore +1 AP subarrays
        2. merge

            for(int i = 1; i + 1 < n; i++) {  // O(n) and this is not O(n ^ 2)
                int diff = nums[i + 1] - nums[i - 1];

                // If diff is odd we cannot add any integer
                if(diff % 2 != 0) {
                    continue;
                }

                int d = diff / 2;

                // Check if nums[i] already is AP with its neighbours means it follows common difference
                if(nums[i] == nums[i - 1] + d) {
                    continue;
                }

                // Check in left part
                int left = 1;
                for(int j = i - 1; j > 1; j--) {
                    if(nums[j] - nums[j - 1] == d) {
                        left++;
                    }
                }

                // Check in right part
                int right = 1;

                for(int j = i + 1; j + 1 < n; j++) {
                    if(nums[j + 1] - nums[j] == d) {
                        right++;
                    }
                }

                res = max(res, left + 1 + right);
            }

            return res;  // We are visiting only twice each element bcz we skip correct position elements and odd diff. so it is O(2n) => O(n)
*/

/*
    // Wrong solution
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int res = 1;
        int i = 1;
        int count = 0;
        int prevLen = 0, prevDiff = 0;

        while(i < n) {
            int diff = nums[i] - nums[i - 1];
            int j = i;

            while(j < n && nums[j] - nums[j - 1] == diff) {
                j++;
            }

            int len = j - i + 1;
            System.out.println(len);

            // We can always change one value to be in arithmetic order
            res = Math.max(res, len + 1);

            // If we can merge add both subarrays
            if(i >= 2 && (nums[i - 2] + prevDiff <= nums[i] || nums[i - 2] - prevDiff >= nums[i])) {
                res = Math.max(res, prevLen + len);
            }

            prevLen = len;
            prevDiff = diff;
            i = j + 1;
        }

        return res;
    }
*/