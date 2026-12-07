class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] s = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (s[i] == 'H') {
                // Already fed
                if (i > 0 && s[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing bucket on the right
                if (i < n - 1 && s[i + 1] == '.') {
                    s[i + 1] = 'B';
                    count++;
                }

                // Otherwise place bucket on the left
                else if (i > 0 && s[i - 1] == '.') {
                    s[i - 1] = 'B';
                    count++;
                }

                // Cannot feed this hamster
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}

/*
    In above code checking right is B is not necessary we can only check left
    // Already fed
    if ((i > 0 && s[i - 1] == 'B') || (i < n - 1 && s[i + 1] == 'B')) {
        continue;
    }

    // This is fine bcz we are placing B from left to right
    // Already fed
    if (i > 0 && s[i - 1] == 'B') {
        continue;
    }
*/

/*
 .hh.hh.

    According my seeings:
        * When we find hamsters check its adjacents:
            - If both are not empty means hamsters is present then return -1 can't feed them.
            - If both are empty try to place at i + 1 bcz it can feed the next hamsters if present. means count 1 and skip next hamsters, bcz it can feed it, in case of h.h
            - If both are not empty place where it is empty and count 1.

        solve(0 if(s[0] == '.') send 1, s);

        solve(int idx, String s) {
            // Can't feed if hamsters are present both side
            if((idx > 0 && idx < n) && (s[idx - 1] == h && s[idx + 1] == h)) {
                return -1;
            }

            // Skip empty
            if(s[idx] == '.') {
                count += solve(idx + 1, s);
            }

            if((idx > 0 && idx < n) && (s[idx - 1] == '.' && s[idx + 1] == '.')) {
                // Can feed both by placing bucket in mid
                if(idx < n - 2 && s[idx + 2] == 'h') {
                    count += 1 + solve(idx + 3, s);
                }
            }   

            if((idx < 0 && idx < n) && (s[i - 1] == '.' || s[i + 1] == '.')) {
                // Can feed only one hamsters
                count += 1 + solve(idx + 1, s);
            }


            return count;
        }

    // Another try understanding problem clearly there are just 3 cases:
        1. Place a bucket if it can feed current and next hamsters
        2. Otherwise, Place a bucket on left, if avialable,
        3. Otherwise, return -1;

        solve(idx, s) {
            // Can't feed if hamsters are present both side
            if((idx > 0 && idx < n) && (s[idx - 1] == h && s[idx + 1] == h)) {
                return -1;
            }

            if(s[idx] == h) {
                if(idx < n - 2 && s[idx + 1] == '.' && s[idx + 2] == 'h') {
                    s[idx + 1] = 'B';
                    count = 1 + solve(idx + 3, s);
                }

                if(idx > 0 && s[idx - 1] == '.') {
                    s[idx - 1] = 'B';
                    count = 1 + solve(idx + 1, s);
                }
            }
        }

        // another try
        solve(idx, s) {
            // Base case
            if(idx == n) {
                return 0;
            }

            // Already placed the bucket
            if(s[idx] == 'h' && ((idx > 0 && s[idx - 1] == 'B') || (idx < n - 1 && s[idx + 1] == 'B'))) {
                return solve(idx + 1, s);
            }

            // Can feed both h.h
            if(s[idx] == 'h' && (idx < n - 2 && s[idx + 1] == '.' && s[idx + 2] == 'h')) {
                s[idx + 1] = 'B';

                int next = solve(idx + 2, s);
                if(next != -1) {
                    return 1 + next;
                }
            }

            // Put a bucket on right side and can feed only one hamster, h..h
            else if(s[idx] == 'h' && (idx < n - 1 && s[idx + 1] == '.')) {
                s[idx + 1] = 'B';
                int next = solve(idx + 2, s);

                if(next != -1) {
                    return 1 + next;
                }
            }

            // Check on left side
            else if(s[idx] == 'h' && (idx > 0 && s[idx - 1] == '.')) {
                s[idx - 1] = 'B';
                int next = solve(idx + 1, s);

                if(next != -1) {
                    return 1 + next;
                }
            }

            // Skip if empty
            else if (s[idx] == '.') {
                return solve(idx + 1, s);
            }

            // Can't feed
            return -1;
        }
*/
