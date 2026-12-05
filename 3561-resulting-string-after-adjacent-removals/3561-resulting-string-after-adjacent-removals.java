class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (sb.length() != 0) {

                int prevIdx = sb.length() - 1;
                int diff = Math.abs(sb.charAt(prevIdx) - ch);

                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(prevIdx);
                    continue;
                }
            }

            sb.append(ch);
        }

        return sb.toString();
    }
}

/*
    public String resultingString(String s) {
        Stack<Integer> st = new Stack<>();
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (!st.isEmpty()) {
                int prevIdx = st.peek();

                int diff = Math.abs(s.charAt(prevIdx) - s.charAt(i));
                if (diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }

            st.push(i);
        }

        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(s.charAt(st.peek()));
            st.pop();
        }

        return sb.reverse().toString();
    }
*/