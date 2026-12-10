class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int secMin = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            if(nums[i] <= min) {
                min = nums[i];
            } else if(nums[i] <= secMin) {
                secMin = nums[i];
            } else {
                return true;
            }
        }

        return false;
    }
}