class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        int res = -1;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';

            if (lastSeen[idx] != -1) {
                res = Math.max(res, i - lastSeen[idx] - 1);
            } else {
                lastSeen[idx] = i;
            }
        }

        return res;
    }
}

/*
    // O(n ^ 2) bcz for each character we search the duplicate character in backwards, instead of that track the first occurenece of each character and when same character is found calculate the max distance.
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
*/

/*
    "abcderfaefb"
*/