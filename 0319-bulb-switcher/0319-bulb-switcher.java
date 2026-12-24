class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}

/*
    Brute force: 
    public int bulbSwitch(int n) {
        boolean[] bulb = new boolean[n];
        Arrays.fill(bulb, true);
        int i = 2;

        while(i <= n) {
            for(int j = i; j <= n; j += i) {
                bulb[j - 1] = !bulb[j - 1];
            }

            i++;
        }

        int res = 0;
        for(int j = 0; j < n;  j++) {
            if(bulb[j]) {
                res++;
            }
        }

        return res;
    }

    - Generating multiples: \(O(n\log n)\)
    - Counting ON bulbs: \(O(n)\)
    - Overall T.C.: \(O(n\log n)\)
    - S.C.: \(O(n)\) for the boolean array.
*/

/*
    count = 10

    i = 1 =>  1  1  1  1  1  1  1  1  1  1
    i = 2 =>  1  0  1  0  1  0  1  0  1  0
    i = 3 =>  1  0  0  0  1  1  1  0  0  0
    i = 4 =>  1  0  0  1  1  1  1  1  0  0
    i = 5 =>  1  0  0  1  0  1  1  1  0  1
    i = 6 =>  1  0  0  1  0  0  1  1  0  1
    i = 7 =>  1  0  0  1  0  0  0  1  0  1
    i = 8 =>  1  0  0  1  0  0  0  0  0  1
    i = 9 =>  1  0  0  1  0  0  0  0  1  1
    i = 9 =>  1  0  0  1  0  0  0  0  1  0


    by what i see the toggle will happen the no.of multiples times, like for bulb 6, its multiple leaving 1, 2, 3, 6 so it will toggle thrice, and if multiple is odd then in end it will be off and if it is even it will be in on state like for case of 4 multiples 2, 4 and 1, At 2 = 0, At 4 = 1
Exactly! You've reached the key observation. Your reasoning is correct.

One small correction in wording: bulb 6 has 4 divisors: 1, 2, 3, 6, so it gets toggled 4 times, not 3.

Let's trace it:

Bulb 6
Round

Toggle

State

1

Yes

ON

2

Yes

OFF

3

Yes

ON

4

No

ON

5

No

ON

6

Yes

OFF

It ends OFF because it was toggled 4 times (an even number).

Bulb 4
Its divisors are 1, 2, 4.

Round

Toggle

State

1

Yes

ON

2

Yes

OFF

3

No

OFF

4

Yes

ON

It ends ON because it was toggled 3 times (an odd number).

Now think one step further
Divisors normally come in pairs:

For 6: (1, 6) and (2, 3) → 2 pairs → even number of divisors.

For 4: (1, 4) and (2, 2) → the divisor 2 pairs with itself.

Question: Which numbers have a divisor that pairs with itself?

Try identifying the pattern. That's the final observation we need to optimize this problem.

No that changes now if multiples is even it is in off and odd it is in on state, now for each bulb we need its multiples right but that also takes O(n) which we can't go due to constriant of 10^9
Correct! You've identified the remaining problem: even if we count the divisors of every bulb individually, that would still take O(n) or more, which is impossible for n = 10 ^ 9.

But we don't need to calculate the divisors of every number.

Let's use the pairing observation:

Divisors usually occur in pairs: (d, number/d).

Therefore, most numbers have an even number of divisors.

A divisor pairs with itself only when:

d = number / d
​
Rearranging:
  number = d ^ 2
 
So, what happens with a perfect square?

Its square-root divisor pairs with itself, leaving an odd number of divisors.

Your final task
Consider n = 10.

Which bulbs remain ON?

1

4

9

Notice anything?

The answer is simply the number of perfect squares from 1 to n.

Answer = sqrt(n)
 
Java implementation:

public int bulbSwitch(int n) {
    return (int) Math.sqrt(n);
}

T.C.: O(1)
S.C.: O(1)

You derived the optimization from your own brute-force simulation. That's exactly the kind of observation-based problem solving you want to develop for interviews.
*/