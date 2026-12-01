class Solution {

    private long ab, ac, bc, abc;

    public int nthUglyNumber(int n, int a, int b, int c) {
        // Multiply by 1L since value can be very large
        ab = getLCM(1L * a, 1L * b);
        ac = getLCM(1L * a, 1L * c);
        bc = getLCM(1L * b, 1L * c);
        abc = getLCM(getLCM(1L * a, 1L * b), 1L * c);

        long l = 1, r = 2_000_000_000L;
        long res = 2_000_000_000L;
        while(l <= r) {
            long mid = l + (r - l) / 2;

            if(countUglyNumbers(mid, a, b, c) >= n) {
                res = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return (int) res;  // O(logn)
    }

    private long countUglyNumbers(long n, long a, long b, long c) {
        long count = n / a + n / b + n / c;

        count -= n / ab;
        count -= n / ac;
        count -= n / bc;

        count += n / abc;

        return count;
    }

    //  O(log(min(a, b)))
    private long getLCM(long a, long b) {
        if(a == 0 || b == 0) {
            return 0;
        }

        return Math.abs(a / gcd(a, b)) * Math.abs(b);
    }

    private long gcd(long a, long b) {
        while(b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }

        return Math.abs(a);
    }
}

/*
    // It would work with smaller constraints, since constraints are to large so, O(n) would not work, will get TLE
    public int nthUglyNumber(int n, int a, int b, int c) {
        int num = 1;
        int count = 0;

        while(count < n) {
            if(num % a == 0 || num % b == 0 || num % c == 0) {
                count++;
            }

            num++;
        }

        return num - 1;
    }
*/

/*
    Lets see how to solve it optimally

    Thought Process: 
        Ugly No. -> If no. is divisible by atleasy a, b or c

        Ex: n = 3, a = 2, b = 3, c = 5

        Lets see how brute force works:

        Number      Divisible by(2,3 or 5)  Ugly No.
        1               Not Divisible           No
        2               2                       Yes
        3               3                       Yes
        4               2                       Yes
        5               5                       Yes
        6               2,3                     Yes
        7               2                       Yes
        8               2                       Yes
        9               3                       Yes
        10              2,5                     Yes
        ..so on till getting nth ugly no.

        We can see that,
        Intuition - I don't need to find all ugly no.s, Only find until you can get nth ugl no.

        Count of ugly no.s till N = 10 => 8 ->  2, 3, 4, 5, 6, 8, 9, 10   We don't this much

        Count of ugly no.s till N = 9 => 7 ->  2, 3, 4, 5, 6, 8, 9  We don't this much

        Count of ugly no.s till N = 8 => 6 -> 2, 3, 4, 5, 6, 8   We don't this much

        Count of ugly no.s till N = 7 => 5 ->  2, 3, 4, 5, 6   We don't this much


        Count of ugly no.s till N = 2 => 1 ->  2   We need more so increase N

        Count of ugly no.s till N = 3 => 2 ->  2, 3   We need more so increase N

        Count of ugly no.s till N = 4 => 3 ->  2, 3, 4   We found that so return N = 4 as ans

    * We can see that it follows increasing fashion so we can use binary search to find N
        Bcz in each N = 1, 2, 3, 4 .. 10 we are finding count of ugly no.s since it is in ordered fashion use binary search on ans.

        l = 1,  r = 2 * 10 ^ 9  from  Constraints = [1, 2 * 10 ^ 9]

        while(l <= r) {
            mid = l + (r - l) / 2;

            // Function will Count ugly no.s till this mid value
            if(countUglyNos(mid) >= n) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1; 
            }
        }

        return res;

    How to count ugly no.s till mid?
        Ex: N = 10 
        
         a = 2  => Ugly no.s of 2 are = 2, 4, 6, 8, 10, count = 5, which can be simply calculate
                    using N / a => 10 / 2 = 5
         b = 3  => Ugly no.s of 3 are = 3, 6, 9, count = 3, N / b => 10 / 3 = 3
         c = 5  => Ugly no.s of 5 are = 5, 10, count = 2, N / c => 10 / 5 = 2

         count = 5 + 3 + 2 = 10, but is this correct. No, bcz we have counted 6 and 10 twice

         repeat:
            6 = 2, 3   => 6 is lcm 2 and 3
            10 = 2, 5   => 10 is lcm 2 and 5

            So, we must count only once such no.s and also their multiples i.e 6, 12, 18 bcz they are factors of 2 and 3 that is under N. 
            Count of such repeated no.s can be calculated as above only,
                    N / 6 => N / lcm(2, 3)

        Removing all duplicates:
            N / a + N / b + N / c - N / lcm(a, b) - N / lcm(a, c) - N / lcm(b, c) - N / lcm(a, b, c) 
             (This formula can be easily visulaized using Venn diagram see MIK Channel video Ugly Number III)

            Venn Diagram: There is circle for a, b, c with intersections, the ugly no.s by removing duplicates using venn diagram

            |a| + |b| + |c| - |a intersection b| - |a inter c| - |b inter c|

            Ex: for 3 circle intersection lcm(2, 3, 5) = 30, 60, 90

            |a| + |b| + |c| - |a intersection b| - |a inter c| - |b inter c|
            30     30    30

            In (a inter b) = |a|' 30 will be removed
            In (a inter c) = |b|' 30 will be removed
            In (b inter c) = |c|' 30 will be removed

            *** But since this has removed all intersections so actually we must add N / lcm(a, b, c) to that formula

        So formula,
            |a| + |b| + |c| - |a intersection b| - |a inter c| - |b inter c| + |a inter b inter c|

            The above formula is also similar to 12 Math formula of |A U B U C|
            |A U B U C| = |A| + |B| + |C| - |A inter B| - |A inter C| - |B inter C| + |A itr B itr C|

            This above formula is also called as "Inclusion - Exclusion Principle"

        *** So, final formula to remove count till each mid from binary search is to find value of this formula
            N / a + N / b + N / c - N / lcm(a, b) - N / lcm(a, c) - N / lcm(b, c) - N / lcm(a, b, c) + N / lcm(a, b, c);

        The formula for lcm is and we will remove this at starting only, so that we would not remove in each call.
            lcm(a, b) = mod(a * b) / gcd(a, b);
            or 
            lcm(a, b) = Math.abs(a / gcd(a, b)) * Math.abs(b);

            for 3 no.s just call:
                lcm(lcm(a, b), c);
*/