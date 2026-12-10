class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        // 3 -> 0, 2 -> 1, 7 -> 2, 1 -> 3
        // nums = {3, 2, 7, 1}
        for(int[] operation : operations) {
            int u = operation[0];
            int v = operation[1];

            if(map.containsKey(u)) {
                int idx = map.get(u);

                nums[idx] = v;

                map.put(v, map.remove(u));
            }
        }

        return nums;
    }
}