// Problem: Find Center of Star Graph
// Link: https://leetcode.com/problems/find-center-of-star-graph/?envType=daily-question&envId=2026-12-31
// Difficulty: Easy

// Approach:
//
// 1. In a star graph, the center node is connected to every
//    other node. Therefore, it must appear in every edge.
//
// 2. Take the two endpoints of the first edge:
//       u1 = edges[0][0]
//       v1 = edges[0][1]
//
// 3. Take the two endpoints of the second edge:
//       u2 = edges[1][0]
//       v2 = edges[1][1]
//
// 4. Since both edges contain the center node, compare
//    their endpoints.
//
// 5. If u1 matches either endpoint of the second edge,
//    u1 is the center.
//
// 6. Otherwise, v1 must be the center.
//
// 7. Return the identified center node.

// T.C. : O(1)
// S.C. : O(1)


class Solution {
    public int findCenter(int[][] edges) {
        int u1 = edges[0][0];
        int v1 = edges[0][1];

        int u2 = edges[1][0];
        int v2 = edges[1][1];

        if (u1 == u2 || u1 == v2) {
            return u1;
        }

        return v1;
    }
}
