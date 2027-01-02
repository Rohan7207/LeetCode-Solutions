// Problem: Second Largest Digit in a String
// Link: https://leetcode.com/problems/second-largest-digit-in-a-string/?envType=daily-question&envId=2027-01-02
// Difficulty: Easy

// Approach:
//
// 1. We need to find the second-largest distinct digit
//    present in the given string.
//
// 2. Start iterating through digits from '9' down to '0'.
//    This ensures we check digits in descending order.
//
// 3. For every digit, use indexOf() to check whether
//    that digit exists in the string.
//
// 4. If the digit exists:
//    - Increment digitsFound.
//    - Since we are traversing in descending order,
//      the first distinct digit found is the largest.
//    - The second distinct digit found is the answer.
//
// 5. Return the digit converted to an integer.
//
// 6. If fewer than two distinct digits exist, return -1.

// T.C. : O(n + 10) = O(n)
// S.C. : O(1)


class Solution {
    public int secondHighest(String s) {
        int digitsFound = 0;

        for (char c = '9'; c >= '0'; c--) {
            if (s.indexOf(c) != -1) {
                digitsFound++;

                if (digitsFound == 2) {
                    return c - '0';
                }
            }
        }

        return -1;
    }
}
