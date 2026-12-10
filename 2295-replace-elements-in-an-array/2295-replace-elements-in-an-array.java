class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) { // O(n)
            map.put(nums[i], i);
        }

        for (int[] operation : operations) { // O(m)
            int u = operation[0];
            int v = operation[1];

            int idx = map.get(u);

            nums[idx] = v;

            map.remove(u);
            map.put(v, idx);
        }

        return nums;
    }
}