class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> map = new HashMap<>();

        for(char[] mapping : mappings) {
            map.computeIfAbsent(mapping[0], k -> new HashSet<>()).add(mapping[1]);
        }

        for(int i = 0; i <= n - m; i++) {
            boolean flag = true;

            for(int j = 0; j < m; j++) {
                char sCh = s.charAt(i + j);
                char subCh = sub.charAt(j);

                if(sCh == subCh) {
                    continue;
                } 
                
                if(!map.containsKey(subCh) || !map.get(subCh).contains(sCh)) {
                    flag = false;
                    break;
                }
            }

            if(flag) {
                return true;
            }
        }

        return false;
    }
}

/*
    // My own attempt to solve with one hint of leetcode, but implementation was wrong, unnecessarily, used the StringBuilder
    class Solution {
        public boolean matchReplacement(String s, String sub, char[][] mappings) {
            int n = s.length();
            int m = sub.length();
            Map<Character, List<Character>> map = new HashMap<>();

            for(char[] mapping : mappings) {
                map.computeIfAbsent(mapping[0], k -> new ArrayList<>()).add(mapping[1]);
            }

            StringBuilder sb = new StringBuilder(sub);
            boolean flag = false;
            for(int i = 0; i < n; i++) {
                int idx = i;
                for(int j = 0; j < m; j++) {
                    char ch = s.charAt(idx);
                    char subCh = sb.charAt(j);
                    if(s.charAt(idx) == sb.charAt(j)) {
                        idx++;
                    } else if(map.containsKey(sb.charAt(j))) {
                        List<Character> chars = map.get(sb.charAt(j));

                        for(int k = 0; k < chars.size(); k++) {
                            sb.replace(j, j + 1, (chars.get(k)).toString());

                            if(s.contains(sb.toString())) {
                                flag = true;
                                break;
                            }
                        }

                        idx++;
                    } else {
                        break;
                    }

                    if(flag) {
                        return true;
                    }
                }
            }

            return false;
        }
    }
*/