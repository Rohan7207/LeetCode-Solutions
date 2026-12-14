class Solution {
    public int countPyramids(int[][] grid) {
        int[][] copy = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }
        
        int res = countInvertedPyramids(grid);

        reverse(copy);

        res += countInvertedPyramids(copy);

        return res;
    }

    private int countInvertedPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int res = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m - 1; j++) {
                // Can grid[i][j] be apex of inverted pyramid
                if (grid[i][j] == 1 && grid[i - 1][j] > 0) {

                    grid[i][j] = Math.min(
                            grid[i - 1][j],
                            Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1])) + 1;

                    res += grid[i][j] - 1;
                }
            }
        }

        return res;
    }

    private void reverse(int[][] matrix) {
        int top = 0;
        int bottom = matrix.length - 1;

        while (top < bottom) {
            int[] temp = matrix[top];
            matrix[top] = matrix[bottom];
            matrix[bottom] = temp;

            top++;
            bottom--;
        }
    }
}

/*
    A pyramind plot of land is defined,
        - The number of cells in the set has to be greater than 1 and all cells must be fertile.
        - The apex of pyramid is topmost cell of pyramid,
        - The height of a pyramid is the number of rows it covers. Let (r, c) be the apex of the pyramid, and its height be h. Then, the plot comprises of cells (i, j) where r <= i <= r + h - 1 and c - (i - r) <= j <= c + (i - r).
        - Same valid for inverse pyramid plot, The apex of an inverse pyramid is the bottommost cell of the inverse pyramid. The height of an inverse pyramid is the number of rows it covers. Let (r, c) be the apex of the pyramid, and its height be h. Then, the plot comprises of cells (i, j) where r - h + 1 <= i <= r and c - (r - i) <= j <= c + (r - i).

            Ex:   0  0  0  0  0
                  0  0  1  0  0  
                  0  1  1  1  0
                  1  1  1  1  1

                * The apex is cell (1, 2)
                * The height is no.of rows its covers which is 3
                * In general, if (r, c) is apex and height h, the plot comprises cells (i, j) 
                  where r <= i <= r + h - 1 and c - (i - r) <= j <= c + (i - r).

        Approach:

            Ex:
                    0  1  2  3  4  5  6
                0            1
                1         1  1  1 
                2      1  1  1  1  1 
                3   1  1  1  1  1  1  1

            Lets take small ex and visualize concepts:

                1  1  1  1  1
                1  1  1  1  1
                1  1  1  1  1

             * Lets take small inverted pyramid apex, (1, 2) and cells (0, 1), (0, 2), (0, 3) and bigger pyramid contains this pyramid, apex, (2, 2) and cells (1, 1), (1, 2), (1, 3), (0, 0), (0, 1), (0, 2), (0, 3), (0, 4).

             * Lets take bigger pyramid and ensure its apex is 1(2, 2), and instead of checking every cell that whether it is an 1 or not for every possible pyramids, we can just ask the smaller pyramids for, ex ask cell (1, 1) that can you make the pyramid on your own, then it tells yes I can make pyramid of height 2. and aslo ask (1, 3) which also make pyramid of the pyramid of height 2, and now if both cells (1, 1) and (1, 3) makes an individual pyramids then it gurantees all cells are 1's now ask only cell above it, (1, 2) which is also 1, so this makes it a bigger pyramid.

             Steps:
                * We make sure that the bigger pyramid we are to make, its apex must be 1, [i][j] = 1,
                * Ask whether [i - 1][j - 1] can form pyramid or not.
                * Ask whether [i - 1][j + 1] can form pyramid or not.
                * Check whether [i - 1][j] is 1 or not. If it is 1, it can form pyramid.

        Lets take bigger ex:

            0 0 1 1 1 1 1 1
            0 1 1 1 1 1 1 1
            0 1 1 1 1 1 1 1
            0 1 1 1 1 1 1 1

        Consider we are checking a cell (3, 3) can form pyramid or not,
            At cell (3, 3) => Check cell is 1, yes it is 
            Check [i - 1][j - 1] can form pyramid, it can form pyramid of h = 2. bcz there are 0's
            Check [i - 1][j + 1] can form pyramid, yes it can form a pyramid of h = 3.
            Check [i - 1][j] = 1 or not, yes value is 1.

            [i][j] = 1, [i - 1][j - 1] => h = 2, [i - 1][j + 1]  = 3, [i - 1][j] = 1

            We can form a pyramid of height 3, since left part is not givig h = 3, so it is min(2, 3) + 1, = 3.

            * To store the height of pyramids at traversal, we can convert the current value to that height

            grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                

        Lets demostrate this idea,

                1  1  1  1  1
                1  1  1  1  1
                1  1  1  1  1

            Modified:
            At cell 1st row not possible,

            At cell (1, 0) not possible

            At cell (1, 1) => min((0, 0), (0, 2)) + 1 => min(1, 1) + 1 = 2

                1  1  1  1  1
                1  2  1  1  1
                1  1  1  1  1

            Same till cell (1, 3)
                1  1  1  1  1
                1  2  2  2  1
                1  1  1  1  1

            At cell (2, 1) => min((1, 0), (1, 2)) + 1 => min(1, 2) + 1 => 2, and since 2 is non zero so it is fertile land.
                1  1  1  1  1
                1  2  2  2  1
                1  2  1  1  1

            At cell (2, 2) => min(2, 2) + 1 => 3 and for cell (2, 3) it is also 2
                1  1  1  1  1
                1  2  2  2  1
                1  2  3  2  1

            * Till now we only filled the height of each pyramids but we need count of pyramids.
                1  1  1  1  1
                1  2  2  2  1
                1  2  3  2  1

                * By the observation only we can say that for height of pyramid at cell (2, 2) = 3 there are h - 1 pyramids can be formed which is count of pyramids.

        ** So our goal, is to fill the heights of inverted pyramids in each cell of grid, and then count no.of pyramids for every cell h - 1.

        ** But we also need to count normal pyramids, till not we are fillings heights of inverted pyramids. To find the count of normal pyramids, we just need to invert the given grid pyramid. and calculate count of each cell as previous.

        Psuedo code:
            1. res = countInvertedPyramids(grid)
            2. grid.reverse, copy the matrix and then reverse
            3. res += countInvertedPyramids(grid)
            // This problem is based on dp on grids.

            int countInvertedPyramids(grid) {
                for(int i = 1; i < n; i++) {
                    for(j = 1; j < m - 1; j++) {
                        // Is this apex and check upper value, no don't check upper check pyramids heights it can form.
                        if(grid[i][j] && grid[i - 1][j] > 0) {
                            grid[i][j] = Math.min(grid[i - 1][j], Math.min(grid[i - 1][j - 1], 
                                grid[i - 1][j + 1])) + 1;
                            res += (grid[i][j] - 1);  // where grid[i][j] = height of current grid
                        }
                    }
                }
            }

*/