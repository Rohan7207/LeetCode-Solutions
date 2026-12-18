class Solution {
    private long[] prefixSum, prefixCostSum;

    public long minimumCost(int[] nums, int[] cost, int k) {
        // Solve using bottom-up and modified formula which doesn't take i term in it,
        // formula = (prefixSum[0..r] * costSum[l..r]) + (k * costSum[l..n-1]) 
        // where costSum[l..n-1] = prefixCost[n-1] - prefixCost[l-1]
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

        // Base case:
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

/*
    This is recursion code + memoization with modified formula,
    class Solution {

        private int n;
        private long[] memo;
        private long[] prefixSum, prefixCostSum;

        public long minimumCost(int[] nums, int[] cost, int k) {
            // Solve using modified formula which doesn't take i term in it,
            // formula = (prefixSum[0..r] * costSum[l..r]) + (k * costSum[l..n-1]) 
            // where costSum[l..n-1] = prefixCost[n-1] - prefixCost[l-1]
            n = nums.length;
            memo = new long[n + 1];
            Arrays.fill(memo, -1);

            prefixSum = new long[n];
            prefixSum[0] = nums[0];

            prefixCostSum = new long[n];
            prefixCostSum[0] = cost[0];

            for (int i = 1; i < n; i++) {
                prefixSum[i] = prefixSum[i - 1] + nums[i];

                prefixCostSum[i] = prefixCostSum[i - 1] + cost[i];
            }

            return solve(0, k);
        }

        private long solve(int l, int k) {
            if (l == n) {
                return 0;
            }

            if (memo[l] != -1) {
                return memo[l];
            }

            long best = Long.MAX_VALUE;

            long costBeforeStart = (l > 0) ? prefixCostSum[l - 1] : 0;
            long remainingCostSum = prefixCostSum[n - 1] - costBeforeStart; // Sum of cost[l..n-1]

            for (int r = l; r < n; r++) {
                // Take subarray [l..r]
                // Sum of cost[l..r]
                long subCostSum = prefixCostSum[r] - costBeforeStart;

                // Current subarray totalCost => X + Y
                long currSubCost = (prefixSum[r] * subCostSum) + (k * remainingCostSum);

                best = Math.min(best, currSubCost + solve(r + 1, k));
            }

            return memo[l] = best;
        }
    }
*/

/*
    Got TLE
        Time Limit Exceeded: 737 / 759 testcases passed

        class Solution {

            private int n;
            private long[][] memo;
            private long[] prefixSum, prefixCostSum;

            public long minimumCost(int[] nums, int[] cost, int k) {
                // Lets try brute force first which is O(N ^ 3) and gives TLE
                n = nums.length;
                memo = new long[n + 1][n + 1];

                for(long[] a : memo) {
                    Arrays.fill(a, -1);
                }

                prefixSum = new long[n];
                prefixSum[0] = nums[0];

                prefixCostSum = new long[n];
                prefixCostSum[0] = cost[0];

                for(int i = 1; i < n; i++) {
                    prefixSum[i] = prefixSum[i - 1] + nums[i];

                    prefixCostSum[i] = prefixCostSum[i - 1] + cost[i];
                }

                return solve(0, 1, k);
            }

            private long solve(int l, int i, int k) {
                if(l == n) {
                    return 0;
                }

                if(memo[l][i] != -1) {
                    return memo[l][i];
                }

                long best = Long.MAX_VALUE;

                for(int r = l; r < n; r++) {
                    // Take subarray [l..r]
                    long subCostSum = (l == 0 ? prefixCostSum[r] : prefixCostSum[r] - prefixCostSum[l - 1]);

                    long currSubCost = (prefixSum[r] + (long) (k * i)) * subCostSum;

                    best = Math.min(best, currSubCost + solve(r + 1, i + 1, k));
                }

                return memo[l][i] = best;
            }
        }
*/

/*
    We can divide nums into subarrays. The cost of the ith subarray consisting of elements nums[l..r] is:

        (nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r]).

     where that i represents the order of the subarray: 1 for the first subarray, 2 for the second, and so on.

    Return minimum total cost possible from any valid division.

    Ex: nums = {3, 1, 4, 2}, cost = {4, 6, 6, 3}, k = 1

    ** We can see that we have option of dividing a subarray or not bcz in problem we have not been specified on which criteria we should do, so we have choice to divide or not at current point which leads to partition DP writing recursion first.

    * Lets assume that we are starting subarray at idx = 0, means i = 0 = l, now we have option of keeping r at 0 itself and calling recursion to divide remianing portion and also we can keep r at 1, 2, 3 and so on. And we should also keep track of i, the no.of subarrays partitioned in array.

    ** Since we need sum of nums and costs at every possible divided subarray we need to precompute this and remove prefix sum of both nums and cost.

    Initial code based on just problem description:
     solve(l = 0, i = 1);

        // Simple recursion:
        int solve(l, i) {
            best = Int_max;

            // Explore every possible r
            for(int r = l; r < n; r++) {
                Take a subarray [l..r] and compute sum as mentioned in question,
                subArrCostSum = prefixCost[r] - prefixCost[l - 1];  // l...r
                currSubCost = (prefix[r] + k * i) * subArrCostSum;   // 0..r

                // Call next subarray using i = 2. bcz we have chosen one subarray above,
                    solve(r + 1, i + 1);
                best = min(best, currSubCost + solve(r + 1, i + 1));
            }
        }

    ** At this point this recursion seems easy to write but difficulty is in memoization where we need 2 parameters l and i, where l can be upto n, and i in worst case can be total n subarrays.
        memo -> [n + 1][n + 1];

        T.C => The Memo takes O(N ^ 2) bcz there n + 1 * n + 1 states and there is another loop runnig inside which takes O(n) so total is O(n ^ 2 * n) => O(n ^ 3) which gives TLE bcz constraints is 10^3 which can be upto 10 ^ 9.

    How to Optimize further this brute force approach:

        Ex: nums = {3, 1, 4, 2}, cost = {4, 6, 6, 3}, k = 1

        The formula we have been given in question is,
            (nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r]).

            ** Let suppose we have chosen subarray 
                {3, 1} l = 0, r = 1, i = 1
                    formula => (3 + 1 + 1 * 1) * (4 + 6) => 50
                Next subarray {4}, l = 2, r = 2, i = 2
                    formula => {3 + 1 + 4 + 1 * 2} * (6) => 60

                Next subarray {2}, l = 3, r = 3, i = 3
                    formula => {3 + 1 + 4 + 2 + 1 * 2} * (3) => 39

                Total sum is = 50 + 60 + 39 => 149

        ** Now question why we did this dry run??
          ** In recursion code, we always need value of l and r to define a subarray, but we need to carry i which is problem for us, which leads to O(n) from i variable which adds upto O(n ^ 2) of the l and r leading to TLE O(n ^ 3). So lets see how to remove this usage of i in recursion by seeing the above dry runned steps,

        Formula: (nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r]).

                            A                          B                C

            If we resolve this as => (A + B) * C
                                    (A * C) + (A * B)

                                   = (prefixSum[0..r] * costSum[l..r]) + (k * i * costSum[l...r])
                                         (We can easy get this values)    (We need to check whether this 
                                                                            value can be calculated without using i).

        Lets call this terms as X + Y, means totalCost = X + Y for all subarrays. We can prove this X + Y using above equation for above ex dry run.
            Ex: nums = {3, 1, 4, 2} cost = {4, 6, 6, 3} k = 1

            X = (prefixSum[0..r] * costSum[l..r])
             {3, 1} = (3 + 1) * (4 + 6) = 40
             {4} = (3 + 1 + 4) * (6) = 48
             {2} = (3 + 1 + 4 + 2) * (3) = 30

                Total X = 118

            Y = (k * i * costSum[l...r])
              {3, 1} = (1 * 1 * (4 + 6)) = 10
              {4} = (1 * 2 * (6)) = 12
              {2} = (1 * 3 * (3)) = 9

                Total Y = 31

            TotalCost = X + Y => 118 + 31 => 149 which is same as above dry run.

    Lets see how to calculate Y by reducing into simpler formula which doesn't contain i in it.
            nums = {3, 1, 4, 2}
    Let subarray be   1   2  3

        Y = (k * i * cost[l..r])
          = [(k * 1) * c1] + [(k * 2) * c2] + [(k * 3) * c3], where c1, c2 and c3 can be easily retrived
                                                                from cost prefix.

          Lets take k common out, our goal is to prove that we convert into formula where we don't need i term
          => k * [c1 + 2c2 + 3c3]  
          => k * [c1 + c2 + c2 + c3 + c3 + c3];
          => k * [(c1 + c2 + c3) + (c2 + c3) + c3], where (c1 + c2 + c3) is total sum of cost array and then c2 + c3 and c3

          where, (c1 + c2 + c3) => cost sum of subarray1 {3, 1} + cost sum of subarray2 {4} + cost sum of 
                                                subarray3 {2}
                                = (4 + 6) + 6 + 3
                                = 19 => which is sum of cost[0..n - 1]

                (c2 + c3) => cost sum of subarray2 {4} + cost sum of subarray3 {2}
                          =>   (6) + (3)
                          =>    9 => 9 can be written as sum of cost[2..n - 1]

                (c3) => cost sum of subarray3
                    => 3 => which can be written as cost[3..n - 1]

        **** We obseverd that   
        (c1 + c2 + c3) => sum of cost[0..n-1]                               4 + 6 + 6 + 3
                        (this is start of subarray1 since start idx = 0)

        (c2 + c3) => sum of cost[2..n-1]                                       6 + 3         
                    (this is starting point of subarray2)

        (c3) => sum of cost[3..n-1]                                             3         
                    (this is starting point of subarray3)


    Our old formula,
        Y = k * [(c1 + c2 + c3) + (c2 + c3) + (c3)]

        this can be written as,
        Y = k * (sum of cost[0..n-1] + sum of cost[2..n-1] + sum of cost[3..n-1])
                    st = 0               st = 2                   st = 3

            And what the chosen subarrya in {3, 1, 4, 2}
            {3, 1}, l = 0 which is first subarray
            {4}, l = 2 which is second subarray
            {2}, l = 3 which is third subarray

            means to remove start in above formula we can use starting index l of that subarray.

        ** So, all we need for any subarrya is it's starting index = l, which was our goal and we modified it way that it doesn't need count or order of subarray, in modified formula we need start of each subarray which is provided by l.

    ** Simplified formula for a subarray [l..r]
        (X + Y)

      => (prefixSum[0..r] * costSum[l..r]) + (k * i * costSum[l..r])

      by modifying as above,
        => (prefixSum[0..r] * costSum[l..r]) + (k * costSum[l..n-1])

        cost[l..n-1] = costPrefixSum[n - 1] - costPrefixSum[0..l-1]  // which gives sum we needed
                     = costPrefixSum[n - 1] - costPrefixSum[l - 1];

        Now we don't need i in solve(),

    For above recursion, bottom up is,

        dp[n + 1];

        // if(l == n) return 0;
        dp[n] = 0;

        for(int l = n - 1; l >= 0; l--) {
            long best.. remaining cost same

            for(int r = l; r < n; r++) {
                same as above.. till best

                // best = Math.min(best, currSubCost + solve(r + 1, k));
                    best = Math.min(best, currSubCost + dp[r + 1]);  // We need future values of l, so fill dp right to left.
            }

            dp[l] = best;
        }

        // return solve(0)
        return dp[0];
*/