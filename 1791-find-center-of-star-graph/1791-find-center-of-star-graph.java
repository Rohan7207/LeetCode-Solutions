class Solution {
    public int findCenter(int[][] edges) {
        int u1 = edges[0][0];
        int v1 = edges[0][1];

        int u2 = edges[1][0];
        int v2 = edges[1][1];

        if (u1 == u2 || u1 == v2) {
            return u1;
        }

        if (v1 == u2 || v1 == v2) {
            return v1;
        }

        return -1;
    }
}

/*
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
*/