class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        while (k > 0) {
            int max = -1;
            int maxIdx = 0;
            for (int j = 0; j < 26; j++) {
                if (freq[j] > max) {
                    max = freq[j];
                    maxIdx = j;
                }
            }

            freq[maxIdx] = 0;
            k--;
        }

        int minDeletions = 0;
        for (int i = 0; i < 26; i++) {
            minDeletions += freq[i];
        }

        return minDeletions;
    }
}