class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int n = s.length();
        int res = -1;

        for (int i = 0; i < n; i++) {
            int left = i;
            int right = n - 1;

            while (right > left && s.charAt(left) != s.charAt(right)) {
                right--;
            }

            res = Math.max(res, right - left - 1);
        }

        return res;
    }
}

/*
    "abcderfaefb"
*/