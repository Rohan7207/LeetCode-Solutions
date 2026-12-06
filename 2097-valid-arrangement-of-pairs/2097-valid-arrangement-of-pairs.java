// Problem: Valid Arrangement of Pairs
// Link: https://leetcode.com/problems/valid-arrangement-of-pairs/?envType=daily-question&envId=2026-12-06
// Difficulty: Hard

// Approach:
//
// 1. Treat each pair [u, v] as a directed edge from u to v.
//    We need to arrange all edges so that the destination of
//    one edge becomes the source of the next edge.
//
// 2. Build a directed adjacency list using HashMap<Integer, List<Integer>>.
//    HashMap is required because node values can be as large as 10^9.
//
// 3. Calculate the in-degree and out-degree of every node.
//    - In-degree: Number of incoming edges.
//    - Out-degree: Number of outgoing edges.
//
// 4. Find the starting node of the Eulerian path.
//    - If outDegree - inDegree == 1, that node is the start.
//    - If no such node exists, an Eulerian circuit exists,
//      so we can start from any node with an outgoing edge.
//
// 5. Apply Hierholzer's Algorithm using DFS.
//    - Pick an unused outgoing edge.
//    - Remove that edge from the adjacency list.
//    - Recursively visit its destination.
//    - When no outgoing edges remain, add the current node
//      to the Euler path.
//
// 6. Reverse the Euler path because nodes are added after
//    exhausting their outgoing edges.
//
// 7. Construct the answer:
//    Every two consecutive nodes in the Euler path form an edge.
//    eulerPath[i] -> eulerPath[i + 1].

// Time Complexity: O(E), where E is the number of pairs.
// - Every edge is visited and removed exactly once.
// - Reversing the path and constructing the result take O(E).
//
// Space Complexity: O(V + E).
// - Adjacency list and degree maps require O(V + E).
// - Euler path requires O(E).
// - Recursive DFS call stack requires O(E) in the worst case.


class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // Find the StartNode of the Euler Path
        int startNode = pairs[0][0];

        for (int node : adj.keySet()) {
            if (outDegree.getOrDefault(node, 0)
                    - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }

        List<Integer> eulerPath = new ArrayList<>();

        dfs(startNode, adj, eulerPath);

        Collections.reverse(eulerPath);

        int[][] res = new int[n][2];
        for (int i = 0; i < eulerPath.size() - 1; i++) {
            res[i][0] = eulerPath.get(i);
            res[i][1] = eulerPath.get(i + 1);
        }

        return res;
    }

    private void dfs(int curr, Map<Integer, List<Integer>> adj, List<Integer> eulerPath) {

        List<Integer> neighbours = adj.get(curr);

        while (neighbours != null && !neighbours.isEmpty()) {
            int neigh = neighbours.remove(neighbours.size() - 1);

            dfs(neigh, adj, eulerPath);
        }

        eulerPath.add(curr);
    }
}
