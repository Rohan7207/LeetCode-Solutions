class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        for(int i = 0; i < n; i++) {
            if(lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;

                if(right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        int currSum = 0;
        int res = 0;

        // On the fly on building cummulative sum, we are finding where to add bulbs
        for(int i = 0; i < n; i++) {
            currSum += diff[i];

            if(currSum == 0) {
                res++;

                currSum = 1;

                int right = Math.min(n - 1, i + 2);

                if(right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        return res;
    }
}

/*
    // Using DAT, above is also DAT (Difference Array Technique) but above updates currSum = 1 and mark range for current installed additional bulb and handle range by marking diff[r + 1] -= 1, this does directly by incrementing i += 3.
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;

                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        boolean[] vis = new boolean[n];
        int curr = 0;

        for (int i = 0; i < n; i++) {
            curr += diff[i];

            if (curr > 0) {
                vis[i] = true;
            }
        }

        int light = 0;
        int i = 0;

        while (i < n) {
            if (vis[i]) {
                i++;
            } else {
                light++;

                i += 3;
            }
        }

        return light;
    }
*/

/*
    For each position i:

        - If lights[i] = v, where v > 0, there is a working bulb at position i that illuminates every position from max(0, i - v) to min(n - 1, i + v), inclusive.

                i - v ------ i -------- i + v
        - If lights[i] = 0, there is no working bulb at position i.

     We may install additional bulbs at any positions. Each additional bulb installed at position j illuminates positions from max(0, j - 1) to min(n - 1, j + 1), inclusive.
            j - 1 --------- j -------- j + 1

    Thought Process:
        lights = {0, 0, 0, 2, 0}

        * No matter what we have to find which positions are already illumintated to find required minimum bulbs.

        Step 1: Update position receiving light with existing bulb.
            For i = 2, in left max(0, 3 - 2) = 1,
                    in right min(n - 1, 3 + 2) = min(4, 5) = 4
                * So we would mark positions 1, 2, and 4 as 1, so that in next step we can get positions which are not illuminated by going on left and marking as 1 and same on right side.
            So, only first position is left unilluminated.

        ** But above making 1 may take to much time in case of bigger array. This is taking O(n^2).

        Ex: {0, 0, 0, 2, 0}

            now we have to mark for range of 3 - v to 3 + v and update as 1, So seeing it, it is similar to range update method which is used in Segmen Tree, But we can solve this without using Segment tree, Use DAT, Difference Array Technique which also does same which updates at the given range.

        Using DAT:
            Ex: lights = {0, 0, 0, 2, 0}, n = 5

                diff = {},  take same as n

            * For non-zero value we remove left = max(0, i - v) and right = min(n - 1, i + v)
            * DAT tells first take same size n array, and remove left and right of that range now to update the range values by 1, we don't need to mark every position, it says that just mark left position, i.e. 
                diff[left] += 1
                diff = {0, 1, 0, 0, 0}
              and in right position first check outbounds,
                if(right + 1 < n) {
                    diff[right + 1] -= 1;
                }

              * Since we will take cumulative sum while marking the position in range so we would mark right + 1, like, at index 1, sum = 1, mark as 1, at index, sum = 1 + 0, mark as 1 bcz > 0, so on till range right value.

        DAT:
            1. (L, R) find left and right points
            2. diff[L] += 1
            3. if(R + 1 < n) diff[R + 1] -= 1
            4. In next traversal we update range by taking cumulative sum on diff array

            diff = {0, 1, 0, 0, 0}
            cumulative sum = {0, 1, 1, 1, 1}, this tells that index which are non-zero ware which visible by existing bulbs intensity on position 3, which was our goal, to achieve.

        ** Now we have updated the visible indices of existing bulbs using DAT efficiently(O(n)).


      Now, how to put minimum bulb in remaining positions efficiently.

      Ex: lights = {0, 0, 0, 0, 1, 0, 0, 0}

          diff = {}

          At idx = 4, l = 3, r = 6
          diff[l]++, diff[r + 1]--;

          diff = {0, 0, 0, 1, 0, 0, -1, 0}

          cumuSum = {0, 0, 0, 1, 1, 1, 0, 0}, We have marked index 3 to 5 efficiently.

        ** Now lets see how to light up remaining bulbs.
        - The worst possibility is to put bulbs on each zero position in cumuSum array.
        - But this is not necessary, bcz we have told that at each additional bulb it can light up 
        j - 1 to j + 1, So if 0th idx is 0, for minimal requirement we would out bulb at position 1, so that it can light up 0 and 2 index,

        - So gredily place the bulb at i + 1 position so that it can light up at position i + 2, and if i + 2 is already illuminated then it is good, but to add minimum bulbs gridily place bulb at i + 1, at zero value of cummSum and move pointer to i += 3, bcz we have illuminated positions, i, i + 1, i + 2.

        cumSum = 0, count = 0; // Bulb installed

        // On diff array
        for(int i = 0; i < n; i++) {
            currSum += diff[i];

            // It needs to lighted up,
            if(currSum == 0) {
                count++;  // Installed 1 bulb at i + 1, which also illuminates i + 2,

                // So now instead marking the positions as 1, at i, i + 1, i + 2, make currSum as 1, bcz since cumulative sum is 0, by making it as 1, it can skip index i + 1 and i + 2, bcz we need zero values to light up.
                currSum = 1;  // Helps to light up i + 1 and i + 2.

                // Now this currSum = 1, must be valid only till i + 2 index, bcz it should'nt be carried to next lighted indexes, so find range of this that is r = i + 2,
                int r = min(n - 1, i + 2);

                // Mark r + 1, as marked currsum range value, So in the flow of above, 
                At i = 0, mark i + 1 as lighted, so currSum = 1, and r = 2 mark diff[r + 1=3] -= 1, it was 1, and mark as 0, at idx = 1, currSum = 1 + 0, 1 leave, at idx = 2, currSum = 1 + 0, 1 leave, now at idx = 3, currSum = 1 + 0, 1 so leave which was our goal, to mark addition bulb range.
                if(r + 1 < n) {
                    diff[r + 1] -= 1;
                }
            }
        }

*/