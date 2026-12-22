class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int minDeletions = 0;
        while (distinct > k) {
            int min = Integer.MAX_VALUE;
            int minIdx = -1;

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 && freq[i] < min) {
                    min = freq[i];
                    minIdx = i;
                }
            }

            minDeletions += freq[minIdx];
            freq[minIdx] = 0;
            distinct--;
        }

        return minDeletions;
    }
}

/*
    // Greedily removing max frequencies, my idea of solving without help or hints, above is according to question mentioned by chosing min frequencies and keeping distinct char count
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
*/