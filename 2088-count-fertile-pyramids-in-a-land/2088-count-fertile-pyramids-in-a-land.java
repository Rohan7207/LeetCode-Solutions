// Problem: Count Fertile Pyramids in a Land
// Link: https://leetcode.com/problems/count-fertile-pyramids-in-a-land/?envType=daily-question&envId=2026-12-14
// Difficulty: Medium

// Approach:
//
// 1. A pyramid can be counted using DP by processing the grid
//    row by row, from top to bottom.
//
// 2. Create a deep copy of the original grid because the DP
//    calculation modifies the grid in place.
//
// 3. Count inverted pyramids using the original grid.
//
// 4. For every cell (i, j), starting from row 1 and excluding
//    boundary columns:
//
//    - Check whether the current cell contains 1.
//    - Calculate the maximum pyramid height using the minimum
//      DP value among the three cells in the previous row:
//
//        grid[i][j] = 1 + min(
//            grid[i-1][j],
//            grid[i-1][j-1],
//            grid[i-1][j+1]
//        )
//
//    - Add grid[i][j] - 1 to the answer because the smallest
//      pyramid (height 1) is not counted.
//
// 5. Reverse the copied grid vertically.
//
// 6. Run the same DP function again to count pyramids in
//    the opposite orientation.
//
// 7. Add both results and return the answer.

// T.C.: O(n * m)
// S.C.: O(n * m) for the deep copy.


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
