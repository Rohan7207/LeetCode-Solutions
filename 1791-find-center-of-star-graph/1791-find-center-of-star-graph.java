class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] indegree = new int[n + 1];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            indegree[u]++;
            indegree[v]++;
        }

        for (int i = 1; i <= n; i++) {
            if (indegree[i] == n - 1) {
                return i;
            }
        }

        return -1;
    }
}