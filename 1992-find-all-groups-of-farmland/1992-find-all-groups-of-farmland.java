// Problem: Find All Groups of Farmland
// Link: https://leetcode.com/problems/find-all-groups-of-farmland/?envType=daily-question&envId=2026-12-15
// Difficulty: Medium

// Approach:
//
// 1. Traverse the entire matrix using two nested loops.
//
// 2. Whenever we encounter land[i][j] == 1, we have found
//    the top-left corner of a farmland group.
//
// 3. Initialize an array bottomRight = {i, j} to track
//    the bottom-right corner of this farmland group.
//
// 4. Start DFS from (i, j) to visit all connected land cells.
//
// 5. During DFS:
//    - Check boundaries and whether the current cell is land.
//    - Update the maximum row and maximum column.
//    - Mark the visited cell as 0 to avoid visiting it again.
//    - Explore all four directions: up, down, left and right.
//
// 6. After DFS finishes, bottomRight contains the bottom-right
//    coordinates of the farmland group.
//
// 7. Store the result as:
//       {topRow, leftCol, bottomRow, rightCol}
//
// 8. Convert the list of int[] into int[][] and return it.

// T.C.: O(m * n)
// S.C.: O(m * n) for the DFS recursion stack in the worst case,
//       excluding the output.


class Solution {

    private int m, n;

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int[] bottomRight = new int[] { i, j };

                    dfs(land, i, j, bottomRight);

                    list.add(new int[] { i, j, bottomRight[0], bottomRight[1] });
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }

    private void dfs(int[][] land, int row, int col, int[] bottomRight) {
        if (row < 0 || row >= m || col < 0 || col >= n || land[row][col] == 0) {
            return;
        }

        bottomRight[0] = Math.max(bottomRight[0], row);
        bottomRight[1] = Math.max(bottomRight[1], col);

        land[row][col] = 0;

        dfs(land, row + 1, col, bottomRight);
        dfs(land, row - 1, col, bottomRight);
        dfs(land, row, col + 1, bottomRight);
        dfs(land, row, col - 1, bottomRight);
    }
}
