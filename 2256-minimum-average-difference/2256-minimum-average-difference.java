class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        int min = Integer.MAX_VALUE;
        int minIdx = 0;
        long leftSum = 0;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (totalSum - leftSum) / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                minIdx = i;
                min = (int) diff;
            }
        }

        return minIdx;
    }
}

/*
    // Using extra space, can solve using running sum
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        int min = Integer.MAX_VALUE;
        int minIdx = 0;
        for (int i = 0; i < n; i++) {
            long sum1 = prefix[i];
            long sum2 = prefix[n - 1] - sum1;

            long diff = 0;
            if (i == n - 1) {
                diff = Math.abs((sum1 / (i + 1)) - 0);
            } else {
                diff = Math.abs((sum1 / (i + 1)) - (sum2 / (n - i - 1)));
            }

            if (diff < min) {
                minIdx = i;
                min = (int) diff;
            }
        }

        return minIdx;
    }
*/