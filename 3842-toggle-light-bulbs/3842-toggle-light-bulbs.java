class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        int n = bulbs.size();

        for (int i = 0; i < n; i++) {
            freq[bulbs.get(i)]++;
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < 101; i++) {
            if (freq[i] == 0) {
                continue;
            }

            if (freq[i] % 2 != 0) {
                res.add(i);
            }
        }

        return res;
    }
}