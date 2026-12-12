class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        // int n = s.length();
        // int m = t.length();

        // int[] left = new int[n];
        // Arrays.fill(left, m);

        // int[] latest = new int[n];
        // Arrays.fill(latest, -1);

        // int j = 0;
        // for (int i = 0; i < n; i++) {
        //     char ch = s.charAt(i);

        //     while (j < m) {
        //         char tCh = t.charAt(j);

        //         if (ch == tCh) {
        //             left[i] = j;
        //             j++;
        //             break;
        //         }

        //         j++;
        //     }
        // }

        // j = m - 1;
        // for (int i = n - 1; i >= 0; i--) {
        //     char ch = s.charAt(i);

        //     while (j >= 0) {
        //         char tCh = t.charAt(j);

        //         if (ch == tCh) {
        //             latest[i] = j;
        //             j--;
        //             break;
        //         }

        //         j--;
        //     }
        // }

        // for (int i = 0; i < n; i++) {
        //     int prefixEnd = (i == 0) ? -1 : left[i - 1];
        //     int suffixStart = (i == n - 1) ? m : latest[i + 1];

        //     boolean prefixValid = (i == 0 || prefixEnd != m);
        //     boolean suffixValid = (i == n - 1 || suffixStart != -1);

        //     if (prefixValid && suffixValid && prefixEnd + 1 < suffixStart) {
        //         return true;
        //     }
        // }

        // return false;

        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        Arrays.fill(left, m);

        int[] right = new int[n];
        Arrays.fill(right, -1);

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                break;
            }

            left[i] = j + 1;
            j++;
        }

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j > 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j == 0) {
                break;
            }

            right[i] = j - 1;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int leftFree = (i == 0 ? 0 : left[i - 1]);
            int rightFree = (i == n - 1 ? m - 1 : right[i + 1]);

            if (leftFree <= rightFree) {
                return true;
            }
        }

        return false;
    }
}

// T.C.: O(n + m)
// S.C.: O(n)

// Approach: Prefix and Suffix Matching + Greedy

// Use greedy prefix and suffix matching to determine whether there is an available position in t where one character of s can be replaced.

/*
    2. Key Observation
The important observation is that we don't need to try every possible replacement character.

Why?

The problem allows replacing a character with any lowercase English letter. Therefore, we only need to find an available position in t between the matched prefix and suffix.
3. How We Came Up With It
Imagine:
s = "abcdef"
t = "axbycdef"


We calculate:
left[]   = [0, 2, 4, 5, 6, 7]
latest[] = [0, 2, 4, 5, 6, 7]


Suppose we choose i = 2, meaning we replace 'c'.
s = a b [c] d e f


- Prefix "ab" ends at left[1] = 2.
- Suffix "def" starts at latest[3] = 5.
Therefore:
prefixEnd   = 2
suffixStart = 5

prefixEnd + 1 < suffixStart
3 < 5  // true


There is an available position between them.
4. Important Lines / Magic Line
Magic line:
prefixEnd + 1 < suffixStart


This ensures that at least one position is available for the replaced character.

Boundary handling:
int prefixEnd = (i == 0) ? -1 : left[i - 1];
int suffixStart = (i == n - 1) ? m : latest[i + 1];


- If i == 0, there is no prefix, so use -1.
- If i == n - 1, there is no suffix, so use m.
This allows us to handle the first and last positions using the same condition.
5. Pattern Recognition
Recognize this approach when a problem involves:
- Matching a sequence in order.
- Modifying or removing one element.
- Checking whether the remaining prefix and suffix can be matched independently.
- Finding a valid gap between two ordered subsequences.

Pattern: Greedy + Prefix/Suffix Preprocessing.

6. Complexity Analysis
Complexity	Explanation
Time: O(n + m)	Two-pointer forward traversal, backward traversal, and final loop.
Space: O(n)	Two arrays of size n.

One correction in your code
You have:
int[] latest = new int[n];
Java initializes this array with zeros. But your algorithm expects -1 for unmatched suffix characters.

Add:
Arrays.fill(latest, -1);
Also, boolean canReplace = true; is unused, so you can remove it.

Your overall algorithm is correct after these small cleanups.
*/