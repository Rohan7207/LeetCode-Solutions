class Solution {

    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int len = requests.length;
        boolean[] res = new boolean[len];
        for (int i = 0; i < len; i++) {
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);

            // Case1: Both people already belong to the same component
            if (rootU == rootV) {
                res[i] = true;
                continue;
            }

            boolean valid = true;

            // Case2: They belong to different component check every restrictions
            for (int[] restrict : restrictions) {
                int rootX = find(restrict[0]);
                int rootY = find(restrict[1]);

                // Check both {0, 1} and {1, 0} since indirect path is not allowed
                if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                    valid = false;
                    break;
                }
            }

            // Merge only if no restriction is violated
            if (valid) {
                parent[rootV] = rootU;
                res[i] = true;
            }
        }

        return res;
    }

    private int find(int x) {
        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }
}

/*
    0 -> 1,
    1 -> 0, 2
    2 -> 1, 3
    3 -> 2

    Request:
    (0, 4) -> true
    (1, 2) -> false
    (3, 1) -> true
    (3, 4) -> false
*/

/*

    class DSU {
        int[] parent;

        DSU(int n) {
            parent = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        // Find the representative of a group
        int find(int x) {
            if (parent[x] == x) {
                return x;
            }

            return find(parent[x]);
        }

        // Merge two groups
        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);

            if (rootA == rootB) {
                return;
            }

            parent[rootB] = rootA;
        }
    }

    Optimization 1 — Path Compression
    Consider a long chain:
    5 → 4 → 3 → 2 → 1 → 0


    Calling find(5) requires traversing the entire chain.

    We can make future searches faster using Path Compression.

    Instead of simply returning the root, we update every visited node to point directly to the root.

    Before:
    5 → 4 → 3 → 2 → 1 → 0


    After find(5):
    5 ─┐
    4 ─┤
    3 ─┤
    2 ─┤→ 0
    1 ─┘


    Code
    int find(int x) {
        if (parent[x] == x) {
            return x;
        }

        parent[x] = find(parent[x]);

        return parent[x];
    }


    Understand this important line:
    parent[x] = find(parent[x]);


    It does two things:
    1. Recursively finds the root.
    2. Directly connects the current node to that root.
    This reduces the tree height over time.
    7. Optimization 2 — Union by Size
    There is another issue.

    Suppose we have two groups:
    Group A: 100 elements
    Group B: 2 elements


    If we attach the root of the larger group below the smaller group, we might create a deeper tree.

    Instead, attach the smaller group below the larger group.

    For this, maintain another array:
    int[] size = new int[n];


    Initially:
    for (int i = 0; i < n; i++) {
        parent[i] = i;
        size[i] = 1;
    }


    When merging:
    void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }


    Now the smaller tree always gets attached under the larger tree.
    8. Optimized DSU — What you should use in LeetCode
    Recommended implementation

    class DSU {
        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] == x) {
                return x;
            }

            return parent[x] = find(parent[x]);
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);

            if (rootA == rootB) {
                return;
            }

            if (size[rootA] < size[rootB]) {
                int temp = rootA;
                rootA = rootB;
                rootB = temp;
            }

            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }
*/