class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;
            }

            if (k == 0) {
                return s;
            }
        }

        return "";
    }
}

/*
    // Above is HashMap + Second traversal, this takes O(n ^ 2) in worst case due to list.remove()
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Set<String> seen = new HashSet<>();
        List<String> res = new ArrayList<>();
        int count = 0;

        for (int i = 0; i < n; i++) {
            String s = arr[i];

            if (seen.contains(s)) {
                res.remove(s);
            } else {
                seen.add(s);
                res.add(s);
            }
        }

        return res.size() < k ? "" : res.get(k - 1);
    }
*/