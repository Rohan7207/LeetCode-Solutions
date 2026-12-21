class Solution {

    private int m, n;
    private int[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        m = s1.length();
        n = s2.length();

        memo = new int[41][41][1999];

        for (int[][] grid : memo) {
            for (int[] row : grid) {
                Arrays.fill(row, -1);
            }
        }

        return solve(0, 0, 0, s1, s2);
    }

    private boolean solve(int i, int j, int diff, String s1, String s2) {
        // Base case: both strings are fully processed
        if(i == m && j == n) {
            return diff == 0;
        }

        if(memo[i][j][diff + 999] != -1) {
            return memo[i][j][diff + 999] == 1;
        }

        // Case: Digits in s1
        if(i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for(int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = (num * 10) + (s1.charAt(k) - '0');

                // Formed num till i, explore from k + 1
                if(solve(k + 1, j, diff + num, s1, s2)) {
                    memo[i][j][diff + 999] = 1;
                    return true;
                }
            }
        }

        // Case: Digit in s2
        if(j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for(int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = (num * 10) + (s2.charAt(k) - '0');

                // Formed num till j, explore from k + 1
                if(solve(i, k + 1, diff - num, s1, s2)) {
                    memo[i][j][diff + 999] = 1;
                    return true;
                }
            }
        }

        // Case: s1 has extra unmatched characters, consume a letter from s2
        if(diff > 0 && j < n && Character.isLetter(s2.charAt(j))) {
            if(solve(i, j + 1, diff - 1, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        // Case: s2 has extra unmatched characters, consume a letter from s1
        if(diff < 0 && i < m && Character.isLetter(s1.charAt(i))) {
            if(solve(i + 1, j, diff + 1, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        // Case: Both sides are balanced, character must match
        if(diff == 0 && i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
            if(solve(i + 1, j + 1, diff, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        memo[i][j][diff + 999] = 0;
        return false;
    }
}

/*
    We have been given two encoded strings s1 and s2, consisting of lowercase English letters and digites 1-9, return true if there exist an original string that could be encoded as given both s1 and s2, otherwise, return false;

    Note: The test cases are generated such that the number of consecutive digits in s1 and s2 does not exceed 3.
        -> This means suppose, if we have encoded string as "ac1234d"
            * In this string there could be possibility that 1 would be encoded as 'a', or also there is another possibility that 12 would be encoded as 12 characters, and there could be possibility 123 encoded letters, so the question gurantees that test cases are generated such that no.of consecutive digits does not exceed 3 in s1 and s2. means there is no test cases that there is no consecutive digits greater that 3, here there is 4 length which is not possible according to question.

    Thought Process:
        Ex: s1 = "l123e"   s2 = "44"

        Possibilities for s1:
          1. l (123 characters) e
          2. l (12 chars) (3 chars) e
          3. l (1 char = e(assume)) (23 chars) e
          4. l (1 char = e) (2 char = et) (3 char = cod) e, The characters are assumed to bring ans
                => leetcode

        Possibilities for s2:
          1. (44 chars)
          2. (4 chars = leet) (4 chars = code) => leetcode

    Another ex: s1 = "b5"  s2 = "b23"

        * Both first character is 'b' so original string must contain 'b' as first char
        * For s1, we can take any 5 chars
        * For s2, we have option to take 23 chars which we shouldn't bcz doesn't match with s1 to get original string, and we can take 2 and 3 chars which can be equal to s1 if we take same chars like,
            s1 = "babcde"
            s2 = "babcde" where 2 = "ab" and 3 = "cde"

        * By seeing above ex, we can get some idea that we have to maintain two pointers on s1 and s2, and move when they are equal in case of 'b', and when they are different try to explore possibilites, In case of both digits in s1 and s2 like when i = 1 = '5' and j = 1 = '2', we can do 5 - 2 = 3, means 2 characters can be matched, and then we have to check whether we can get 3 characters in s2 if yes then we can return true. Means we can keep diff named variable to keep track of this where,
            diff = How many extra unknown characters we need.

            Another ex:
                s1 = "a2b"   s2 = "a1cb"

            i   j   s[i]    s[j]       diff         Match      Original string 
            0   0    a       a          0            Yes           "a"
                                                    (increment both)   

            1   1    2       1          +2 - 1 = +1   No            "a*" (* means can be filled by
                                    (Means we have got 2                    any character since only
                                    unknown characters from s1              one charcter can be found
                                    and 1 unknown char from s2,             be matched in both)
                                    If difference is positive means
                                    we have extra unknown in s1, so 
                                    we have to check in s2 by incrementing
                                    j and check can we get a charcater that can 
                                    be filled in space of extra unknown of s1) 

            1   2    2      c         1 - 1 = 0                                     "a*c"
                                    ('c' charcater fulfills the required          both can be filled
                                    extra unknown charcater of s1 so diff is 0)
                                
            2   3    b      b           0               yes both match              "a*cb", so return
                                                                                    true.



    Another:
        s1 = "a1cb"   s2 = "a2b"

        i   j   s1[i]   s2[i]   diff                Original string
        0   0    a       a       0                       "a"
        1   1    1       2       1 - 2 = -1               "a*"
                                (-1, means, we can get 1 
                                unknown character here "a*  "
                                but for s2 it needs 2 unknown chars
                                so we will do reverse of 1st example,
                                we will try to search it in s1 by incrementing s1)

        2   1    c       2      -1 + 1 = 0                      "a*c"
                                (Since 'c' of s1 can be fulfill
                                requirement of s1, so diff is 0)
        3   2    b       b      0                               "a*cb" return true bcz i and j goes 
                                                                 out of bond at same time and we will
                                                                not build string.


        Another Ex:
            s1 = "abc"      s2 = "abc"
            * They directly match so return true, where diff is always 0. and when both characters are alphabets in i and j idx, they must always be equal if not we can return false. In case of s1 = "abc" and s2 = "axc" (we can return false bcz b != x, bcz we cannot match bcz diff is 0, means there is no blank space we need fill)

        Story points till now:
            1. diff > 0, means bcz of s1 there was blank space to fill so we would ask s2 to contribute or ask whether it has alphabet it can provide.
            2. diff < 0, means bcz of s2 there was blank space to fill, so we would ask s1 to fill the space by checking whether it as alphabet.
            3. diff = 0, means there is no blank space so charcaters should match at that idx.

        Psuedo code based on above points:
            if(diff > 0 && isAlpha(s2[j])) {
                // Suppose diff = 2, means bcz s1 it needs 2 unknown character.
                // i will not move bcz if j is alpha then it has satisfied only 1 pos, so diff - 1 and increment j
                // If condition is true until, i and j both goes outofbounds we can return true.
                if(solve(i, j + 1, diff - 1, s1, s2)) {
                    return true;
                }
            }

            if(diff < 0 && isAlpha(s1[i])) {
                // Just reverse of above and increment i bcz we are taking character from i.
                if(solve(i + 1, j, diff + 1, s1, s2)) {
                    return true;
                }
            }

            if(diff == 0 && s1[i] == s2[j]) {
                // if diff is 0 and both character match we can increment both pointers and tell recursion to solve further subproblems.
                if(solve(i + 1, j + 1, diff, s1, s2)) {
                    return true;
                }
            }

            return false;


    ** But these is not full proper code for all cases like suppose there is ex:
        * The problem is above we were only taking one digit in account, not different possibilities of consecutive like, 12 and 123 in below, which can increment diff, diff = +12
        or diff = +123, Conventions are for s1 = increment in diff and for s2 decrement in diff
 
           s1 = "122abc"  s2 = "xyzstabc"

           i    j   s1[i]   s2[j]       diff        description         Original
Passingcase 0    0    1        x         +1       s1 has created one         "x"
                                                 blank space, so we would
                                                 ask whether s2 has one 
                                                 char to offer, since j is
                                                 alpha we can take that

            But another possibility canbe that instead of taking 1 we can also take 12
            1   0   12(combined) x      +12     Now we need 12 characters from
                                                s2, x can give 1, 12 - 11, now we need
                                                11 chars form s2, so we go on matching
                                                till s2 can offer, but we cannot get all 
                                                11 chars from s2 has it cannot offer.
                                            

            Another possibility taking 122
            2   0   122         x       +122    Now we need 122 characters from s2, which cannot
                                                so this recursion path will return false.

         So, taking only '1' is best option, means if we take 1, then we need 1 character from s2, so move both pointers,

            1   1   2         y         +2     Now we need 2 characters from s2 yz,  "xyz"
            Another possibility
            2   1   22        y         +23     Now we need 22 from s2, which is not possible and
                                                leads to wrong path

            So we should take only 2, now if we take 2, and i = 1 and j = 2 bcz it has given two chars, so now move both

            2   3   2      z            +2    Now we need 2 characters which can be provided they
                                                are sta.      => "xyzst"

            3   5   a       a           0     Character match increment both  => "xyzsta"

            4   6   b       b           0     Character match increment both  => "xyzstab"

            5   7   c       c           0     Character match increment both  => "xyzstabc"

    Note if at i at 2 = '3' then we could'nt find original sting bcz at 3 requrirement from s2, it will be "xyzsta", now i = 3 = 'a' and j = 6 = 'b' not equal so return false;

    Means:  They both original string when i and j goes out of bound at same time and diff must be 0 there should be any empty spaces left.

        if(i == s1.length() && j == se.length()) {
            return diff == 0;
        }

    Note: When we see any digit in s1 or s2, we should try every possible digits we can make from it like "ab123", we can make 1, 2, 3  or 12, 3 or 123

        if(isDigit(s1[i])) {
            // Try every possible digits of length 3
            int num = 0;

            for(k = i; k < s1.length() && k < i + 3; k++) {
                // Next characters also must be digits to form digit
                if(isDigit(s1[k])) {
                    num = num * 10 + (s1[k] - '0');
                }

                // Call recursion to explore this digit possibility and try every possible paths and for every possible digits, k + 1 bcz we have made a num till k. diff + num and 
                +num bcz it is s1.
                if(solve(k + 1, j, diff + num, s1, s2)) {
                    return true;
                }
            }
        }

        // Exactly do same for case of s2[j] as digit.
        if(isDigit(s2[j])) {
            // Try every possible digits of length 3
            int num = 0;

            for(k = i; k < s2.length() && k < j + 3; k++) {
                // Next characters also must be digits to form digit
                if(isDigit(s2[k])) {
                    num = num * 10 + (s2[k] - '0');
                }

                // Call recursion to explore this digit possibility and try every possible paths and for every possible digits, k + 1 bcz we have made a num till k. diff - num and 
                -num bcz it is s2.
                if(solve(i, k + 1, diff - num, s1, s2)) {
                    return true;
                }
            }
        }

        // The complexity of this problem is to handle the multiple cases.

    Story Points: Write all in recursion solve function
        1. Digit in s1
        2. Digit in s2
        3. diff > 0 && alpha(s2[j]) case
        4. diff < 0 && alpha(s1[i]) case
        5. diff == 9 && s1[i] == s2[j]
        6. return false.

    Important is:
        Memoization: We are passing i, j and diff
            so memo[i][j][diff]
            => memo[41][41][1999], diff can be positive and also can be negative and 41 bcz of constriants given.

            diff filling in memoization:
                * What is max num of digits we can make from string and we have been give consecutive digits cannot exceed 3 so max is -999 to 999.
                * but we cannot add negative no.s as index in memo, to handle negative values we can add 999 as offset to all negative values and also positive values bcz we need unique state to each value of diff we get, which is,
                -999 + 999 = 0
                -998 + 999 = 1
                -997 + 999 = 2
                1 + 999 = 1000
                23 + 999 = 1022
                999 + 999 = 1998

            * Trick to avoid -ve is above we will do [diff + 999] to get each state possible.

            * Another possible way to handle -ve is using Map<String, Boolean> where 
                Key     ->  Value
                "i_y_diff"   T/F       means key is combination of i, y and diff.

*/                                                                        