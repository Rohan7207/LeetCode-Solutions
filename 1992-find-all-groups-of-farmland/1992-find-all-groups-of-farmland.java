class Solution {

    private int m, n;

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<List<Integer>> list = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(land[i][j] == 1) {
                    int[] bottomRight = new int[] {i, j};

                    dfs(land, i, j, bottomRight);

                    list.add(new ArrayList<>(Arrays.asList(i, j, bottomRight[0], bottomRight[1])));
                }
            }
        }

        int len = list.size();
        int[][] res = new int[len][4];
        for(int i = 0; i < len; i++) {
            List<Integer> row = list.get(i);

            for(int j = 0; j < 4; j++) {
                res[i][j] = row.get(j);
            }
        }

        return res;
    }

    private void dfs(int[][] land, int row, int col, int[] bottomRight) {
        if(row < 0 || row >= m || col < 0 || col >= n || land[row][col] == 0) {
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

/*
    It is question of BFS/DFS

    * 1 represents a hectare of farmland.
    * These rectangular areas are called groups. No two groups are adjacent, meaning farmland in one group is not four-directionally adjacent to another farmland in a different group.
    * Find the coordinates of the top left and bottom right corner of each group of farmland. A group of farmland with a top left corner at (r1, c1) and a bottom right corner at (r2, c2) is represented by the 4-length array [r1, c1, r2, c2]

    Approach 1 -> DFS
     * Start dfs at each cell whose value is 1 and cover full group
     * The top-left corner is easy to know it is starting dfs cell.
     * How to remove bottom-right?
     * Mark as visited during dfs

     Bottom right:
        Consider ex:

            0 0 0 0 
            0 1 1 1
            0 1 1 1
            0 1 1 1
            0 0 0 0

        If we start dfs at cell (1, 1) which is top-left corner, and mark full group as visited, for bottom -right if we see it carefully the bottom-right corner coordinates will always be max of row and col i.e. (max r, max c) which is (3, 3), then ans would be [1, 1, 3, 3].

      * So we just need to traverse normally and keep max row and col at each dfs call and each step convert it to 0 to mark as visited.

      ** Same can be done using bfs.
*/