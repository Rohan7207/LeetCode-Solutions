class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long res = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';

            int leftStart = i - lastSeen[idx];
            int rightEnd = n - i;

            res += 1L * leftStart * rightEnd;

            lastSeen[idx] = i;
        }

        return res;
    }
}

/*
    The brute force is to find all substrings which is O(n ^ 2) and findining distinct characters in this substring is O(n). Which gives total O(n ^ 3) which gives TLE.

    * The optimal approach can be derived from brute force only, lets see,
    Ex: s = "abbca"
        All substrings      Unique Characters       Characaters
         a                        1                 (a)
         ab                       2                 (a, b)
         abc                      3                 (a, b, c)
         b                        1                 (b)
         bc                       2                 (b, c)
         c                        1                 (c)
                        Total =  10

        * Instead of finding every substring find the contribution of each character in all substrings where it is present.
            For 'a' => present in a, ab, abc
                Total Appeal = 3
            For 'b' => present in ab, abc, b, bc
                Total Appeal = 4
            For 'c' => present in abc, bc, c
                Total Appeal = 3

            Total is 10.

        ** So we asked each character that in how many substrings your are unique.
            For ex: s = "abc"

            - For 'b', we need the count of contribution of this in possible substrings, To make any substrings we need its starting point and ending point, for 'b'  we need to know what is no.of starting points it can get in left side and possible ending points on right side.
            For 'b':
               Start Points: a, b like, abc, ab, bc, b  
               End points: b, c like, ab, b, abc, bc, though they are same but we need count of pts

               Total Contribution 'b' in substrings as distinct character is = 2 * 2 = 4 that are, ab, bc, b, abc.

        How to find st and end points:
            Suppose: "abc" i is at 1 = 'b'  n = 3

                st = (i + 1)  and end = (n - i)
                    2 * 2 = 4

            At i = 0, 
                 = (i + 1) * (n - i)
                    = 1 * 3 = 3 => a, ab, abc
            
            At i = 2,
                = (i + 1) * (n - i)
                 = 3 * 1 = 3  => c, bc, abc

                = 4 + 3 + 3 => 10,

        Code:
            for(int i = 0; i < n; i++) {
                count += (i + 1) * (n - i);
            }

        ** But this seems easy, but there is one cache or problem in this that is,
            s = "abcb"  n = 4

            i = 1,  'b'         i = 3, 'b'
                ab                  abcb
                abc                 bcb
                abcb                cb
                b                   b
                bc 
                bcb

            * There are duplicates which leads to double count of res, they are, abcb, bcb(and not b
            bcz those are present at different idx).
            ** To avoid the above, we actualy needed to remove the contribution of last 'b' that is ab at idx=0, 1, bcz of their contribution only, we are getting substrings, abcb and bcb.
            So whenever we see character we need to check at what idx did we see it previosly and not take the previos lastseen idx that is, if lastIdx is the previous idx of 'b' where it is seen (1), we will not take 0..lastIdx while making the substring and only take those from lastIdx + 1.

            last[ch] = index??

            Ex: "abcb"
                Our previous formula was, 
                    (i + 1) * (n - i)
                * But since now it leads to duplicate count we must avoid using chars from 0.lastIdx in substring making and start from lastIdx + 1. Which changes only (i + 1) term
                * The formula becomes,

                    Now: a b c b
                    * We need only c and b to make substrings since b is repeated at idx = 1,
                    So we can do (i - 1) * (n - 1)
                                    2       1  =   2, which is correct in above requirement bc, b

                The formula now becomes:
                    (i - last[s[i]]) * (n - i);
                

        Imp Note: * There are many problem which follows this technique like in 2104, and subarray minimums that is,
            Contribution of a character in how many substrings.
                - We find possible st points in left and end points in right side
                - left * right


        Story To code:
            last[26]  = -1;
            res = 0;

            for(i = 0; i < n; i++) {
                lastIdx = last[s[i] - 'a'];

                res += (i - lastIdx) * (n - i);

                // Update lastSeen
                last[s[i] - 'a'] = i;
            }




*/