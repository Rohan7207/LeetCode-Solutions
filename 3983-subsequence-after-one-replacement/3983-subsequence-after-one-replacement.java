class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        boolean canReplace = true;
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        Arrays.fill(left, m);

        int[] latest = new int[n];

        int j = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            while (j < m) {
                char tCh = t.charAt(j);

                if (ch == tCh) {
                    left[i] = j;
                    j++;
                    break;
                }

                j++;
            }
        }

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            while (j >= 0) {
                char tCh = t.charAt(j);

                if (ch == tCh) {
                    latest[i] = j;
                    j--;
                    break;
                }

                j--;
            }
        }

        for (int i = 0; i < n; i++) {
            int prefixEnd = (i == 0) ? -1 : left[i - 1];
            int suffixStart = (i == n - 1) ? m : latest[i + 1];

            boolean prefixValid = (i == 0 || prefixEnd != m);
            boolean suffixValid = (i == n - 1 || suffixStart != -1);

            if (prefixValid && suffixValid && prefixEnd + 1 < suffixStart) {
                return true;
            }
        }

        return false;
    }
}