class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for(String word : words) {
            if(i == n) {
                break;
            }

            if(!s.startsWith(word, i)) {
                return false;
            } 

            i += word.length();
        }

        return i == n;
    }
}