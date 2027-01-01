// Problem: First Bad Version
// Link: https://leetcode.com/problems/first-bad-version/?envType=daily-question&envId=2027-01-01
// Difficulty: Easy

// Approach:
//
// 1. We are given versions from 1 to n, where versions
//    before the first bad version are good, and all versions
//    from the first bad version onwards are bad.
//
// 2. Use binary search to find the first bad version.
//    Initialize:
//       low = 1
//       high = n
//
// 3. Calculate the middle version:
//       mid = low + (high - low) / 2
//
// 4. Check whether mid is a bad version.
//
//    Case 1: isBadVersion(mid) == true
//       - mid could be the first bad version.
//       - Store mid in res.
//       - Search the left half using high = mid - 1.
//
//    Case 2: isBadVersion(mid) == false
//       - The first bad version must be after mid.
//       - Search the right half using low = mid + 1.
//
// 5. Continue until low > high.
//
// 6. Return res, which stores the earliest bad version found.

// T.C. : O(log n)
// S.C. : O(1)


/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int res = 0;
        int low = 1;
        int high = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (isBadVersion(mid)) {
                res = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return res;
    }
}
