class Solution {
    public String resultingString(String s) {
        Stack<Integer> st = new Stack<>();
        int n = s.length();

        for(int i = 0; i < n; i++) {
            if(!st.isEmpty()) {
                int prevIdx = st.peek();
                
                int diff = Math.abs(s.charAt(prevIdx) - s.charAt(i));
                if(diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }
                
            st.push(i); 
        }

        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()) {
            sb.append(s.charAt(st.peek()));
            st.pop();
        }

        return sb.reverse().toString();
    }
}