// Problem: Maximum Profit from Valid Topological Order in DAG
// Link: https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/?envType=daily-question&envId=2026-12-29
// Difficulty: Hard

// Approach:
//
// 1. Build an adjacency list to represent the directed graph.
//    An edge u -> v means u must be completed before v.
//
// 2. Calculate the indegree of every node.
//    A node with indegree 0 has no unfinished prerequisites
//    and is eligible to be selected.
//
// 3. Use a bitmask to represent the nodes already selected.
//    - If bit i is 1, node i is already visited.
//    - If bit i is 0, node i is not yet visited.
//
// 4. Use memoization with size 2^n because there are 2^n
//    possible subsets of visited nodes.
//
// 5. In solve(mask), calculate the current position:
//       pos = Integer.bitCount(mask) + 1
//
//    The number of set bits tells us how many nodes have
//    already been selected.
//
// 6. Try every unvisited node whose indegree is 0.
//    Such a node is currently available for selection.
//
// 7. When selecting node i:
//    - Decrease the indegree of all its children because
//      one of their prerequisites has been completed.
//    - Add score[i] * pos to the total profit.
//    - Recursively solve the remaining graph using
//      mask | (1 << i).
//
// 8. Backtrack by restoring the children's indegrees.
//    This allows us to explore other possible selections
//    without affecting other recursive branches.
//
// 9. Take the maximum profit among all valid choices
//    and store it in memo[mask].
//
// 10. When all nodes are selected, return 0.

// T.C. : O(2^n * (n + E)) 
// S.C. : O(2^n + n + E)


class Solution {

    private int[] memo;

    public int maxProfit(int n, int[][] edges, int[] score) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[n];

        memo = new int[1 << n]; // The maxSize 2 ^ n
        Arrays.fill(memo, -1);

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        return solve(0, n, adj, indegree, score);
    }

    private int solve(int mask, int n, List<List<Integer>> adj, int[] indegree, int[] score) {
        // Base case
        if (mask == (1 << n) - 1) {
            return 0;
        }

        if (memo[mask] != -1) {
            return memo[mask];
        }

        int count = Integer.bitCount(mask);
        int pos = count + 1;

        int maxProfit = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            // Continue if visited
            if ((mask & (1 << i)) != 0) {
                continue;
            }

            // Continue if indegree is not zero
            if (indegree[i] != 0) {
                continue;
            }

            // Decrement the curr node children indegree values
            for (int child : adj.get(i)) {
                indegree[child]--;
            }

            maxProfit = Math.max(maxProfit, (score[i] * pos) +
                    solve(mask | (1 << i), n, adj, indegree, score));

            // Backtrack or undo the indegree values to explore other possibilities.
            for (int child : adj.get(i)) {
                indegree[child]++;
            }
        }

        return memo[mask] = maxProfit;
    }
}
