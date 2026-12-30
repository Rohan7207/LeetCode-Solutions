class Solution {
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
}