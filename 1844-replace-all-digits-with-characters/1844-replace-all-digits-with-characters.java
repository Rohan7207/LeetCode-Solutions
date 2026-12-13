class Solution {
    public String replaceDigits(String s) {
        char[] st = s.toCharArray();
        int n = st.length;

        for (int i = 1; i < n; i += 2) {
            st[i] = (char) (st[i - 1] + st[i] - '0');
        }

        return new String(st);
    }
}