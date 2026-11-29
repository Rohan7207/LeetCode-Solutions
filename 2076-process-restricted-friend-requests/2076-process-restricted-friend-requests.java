// Problem: Process Restricted Friend Requests
// Link: https://leetcode.com/problems/process-restricted-friend-requests/?envType=daily-question&envId=2026-11-29
// Difficulty: Hard

// Approach:
//
// 1. Initialize the parent[] array.
//    Initially, every person belongs to their own component.
//    parent[i] = i.
//
// 2. Process each friend request [u, v] in the given order.
//
// 3. Find the representatives of both people:
//
//       rootU = find(u)
//       rootV = find(v)
//
// 4. If rootU == rootV:
//       Both people already belong to the same component.
//       Accept the request and continue.
//
// 5. Otherwise, check every restriction [x, y].
//
//       rootX = find(x)
//       rootY = find(y)
//
//    If:
//       (rootX == rootU && rootY == rootV)
//       OR
//       (rootX == rootV && rootY == rootU)
//
//    The requested merge would connect a restricted pair.
//    Reject the request.
//
// 6. If no restriction is violated:
//       Merge the two components:
//       parent[rootV] = rootU
//
//       Mark the request as successful.
//
// 7. Return the result array.

// Time Complexity: O(n + q * r * α(n))
// Space Complexity: O(n + q)
//
// n = number of people
// q = number of requests
// r = number of restrictions
// α(n) = inverse Ackermann function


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

            if (rootU == rootV) {
                res[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] restrict : restrictions) {
                int rootX = find(restrict[0]);
                int rootY = find(restrict[1]);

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
