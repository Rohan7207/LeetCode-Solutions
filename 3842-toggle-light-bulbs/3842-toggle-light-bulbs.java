class Solution {
    // public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
    //     int[] freq = new int[101];
    //     int n = bulbs.size();

    //     for (int i = 0; i < n; i++) {
    //         freq[bulbs.get(i)]++;
    //     }

    //     List<Integer> res = new ArrayList<>();
    //     for (int i = 1; i < 101; i++) {
    //         if (freq[i] % 2 != 0) {
    //             res.add(i);
    //         }
    //     }

    //     return res;
    // }
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];

        for(int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 1; i < 101; i++) {
            if (on[i]) {
                res.add(i);
            }
        }

        return res;
    }
}

/*
    Can also do it with using boolean array
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];

        for(int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 1; i < 101; i++) {
            if (on[i]) {
                res.add(i);
            }
        }

        return res;
    }
*/