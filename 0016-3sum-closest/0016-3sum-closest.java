class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        int res = Integer.MAX_VALUE;
        int minDiff = Integer.MAX_VALUE;

        // -4, -1, 1, 2
        for(int i = 0; i < n - 1; i++) {
            int left = i + 1;
            int right = n - 1;

            while(left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if(sum < target) {
                    left++;
                } else if(sum > target) {
                    right--;
                } else {
                    return sum;
                }

                int diff = Math.abs(target - sum);

                if(diff < minDiff) {
                    minDiff = diff;
                    res = sum;
                }
            }
        }

        return res;
    }
}
