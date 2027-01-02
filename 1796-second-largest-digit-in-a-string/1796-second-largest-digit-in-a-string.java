class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max = -1;
        int secMax = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if(Character.isDigit(ch)) {
                int digit = ch - '0';

                if(digit >= max) {

                    if(max != digit) {
                        secMax = max;
                    }
                    
                    max = digit;
                } else if(digit > secMax) {
                    secMax = digit;
                }
            }
        }

        return secMax;
    }
}

/*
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
*/

// Time Complexity: O(10 × n) = O(n)
// Space Complexity: O(1)

// Scan digits from 9 to 0 and return the second distinct digit that appears in the string.

/*
    🔑 Key Observation

There are only 10 possible digits, so instead of processing every digit in the string, we can simply check whether each digit from '9' to '0' exists.

✨ Magic Line / Important Line
if (s.indexOf(c) != -1)

This checks whether the current digit character exists anywhere in the string.

💡 How We Thought to Derive the Solution
The answer must be one of the digits 0 to 9.
Iterate from the largest possible digit (9) down to the smallest (0).
Count the distinct digits that appear.
The second one encountered is the second largest.

✅ Why It Works
Scanning from 9 to 0 guarantees digits are visited in descending order.
indexOf() confirms whether a digit exists at least once.
Counting only existing digits ensures duplicates do not affect the result.
The second existing digit encountered is exactly the second largest distinct digit.

🧩 Pattern Recognition
Enumeration
Character Processing
Constant-Sized Search Space
⭐ Interview Importance

⭐⭐⭐☆☆

This solution demonstrates how to exploit a small fixed domain (10 digits) to avoid extra data structures or sorting.

📚 Similar Problems
LeetCode 414 – Third Maximum Number
LeetCode 1796 – Second Largest Digit in a String
LeetCode 169 – Majority Element
Frequency / Character Enumeration problems
*/

/*
My solution - 
      StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch)) {
                sb.append(ch);
            }
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i = 0; i < sb.length(); i++) {
            int curr = sb.charAt(i) - '0';
            if(first == curr || second == curr) {
                continue;
            }

            if(first < curr) {
                second = first;
                first = curr;
            } else if(second < curr) {
                second = curr;
            }
        }

        if(second == Integer.MIN_VALUE) return -1;

        return second;
*/
/*
     int first = -1, second = -1;
        for(char c : s.toCharArray()){
            if(c >= '0' && c <= '9'){
                int n = c - '0';
                if(n > first){
                    second = first;
                    first = n;
                }
                else if(n > second && n < first) second = n;
            }
        }
        return second;
*/