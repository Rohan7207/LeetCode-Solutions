// Problem: Sort Items by Groups Respecting Dependencies
// Link: https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/?envType=daily-question&envId=2026-12-03
// Difficulty: Hard

// Approach: Topological Sort + Two Directed Graphs
//
// 1. Assign a unique group ID to every item whose group is -1.
//    This ensures every item belongs to exactly one group.
//
// 2. Build two directed graphs:
//
//    Item Graph:
//    - Represents dependencies between individual items.
//    - If item prev must come before item i, add prev -> i.
//    - Increase itemIndegree[i].
//
//    Group Graph:
//    - Represents dependencies between different groups.
//    - If prev and i belong to different groups,
//      add group[prev] -> group[i].
//    - Increase groupIndegree[group[i]].
//
// 3. Perform Topological Sort on both graphs:
//
//    - Item graph gives a valid ordering of individual items.
//    - Group graph gives a valid ordering of groups.
//
// 4. If either graph contains a cycle, return an empty array.
//    A valid ordering is impossible.
//
// 5. Traverse the topologically sorted itemOrder.
//    Group items using their group ID in a HashMap.
//    Since itemOrder is already topologically sorted,
//    the relative item ordering is preserved within each group.
//
// 6. Traverse groupOrder and append all items belonging
//    to each group to the final result.
//
// 7. Convert the result list into an integer array and return.

// Time Complexity: O(n + m + P)
// - Build both graphs: O(n + m + P).
// - Topological sorting: O(n + m + P).
// - Grouping and constructing result: O(n).
//   Here P = total number of dependency edges.
//
// Space Complexity: O(n + m + P)
// - Two adjacency lists: O(n + m + P).
// - Two indegree arrays: O(n + m).
// - Queue, result lists and HashMap: O(n + m).


class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign new group for loners who doesn't belong to any groups
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Make itemGraph and itemIndegree
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        // Make groupGraph and groupIndegree
        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[m];
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Fill this graphs and indegrees
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {
                // Means current i should come before this prev, prev --> i
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // If they does not belong same group then group prev should come before current group i
                if (group[i] != group[prev]) {
                    int prevItemGroup = group[prev];
                    int currItemGroup = group[i];

                    // prevItemGroup --> currItemGroup 
                    groupGraph.get(prevItemGroup).add(currItemGroup);
                    groupIndegree[currItemGroup]++;
                }
            }
        }

        // Call topological sort function
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        Map<Integer, List<Integer>> groupToItemsInOrder = new HashMap<>();

        // Iterate in each items in itemOrder and insert in its correct group
        for (int item : itemOrder) {
            // Get group of current item
            int itemGroup = group[item];

            groupToItemsInOrder.computeIfAbsent(itemGroup, k -> new ArrayList<>()).add(item);
        }

        List<Integer> resList = new ArrayList<>();
        // Iterate in each group and add its values in list
        for (int g : groupOrder) {
            if (groupToItemsInOrder.containsKey(g)) {
                resList.addAll(groupToItemsInOrder.get(g));
            }
        }

        int len = resList.size();
        int[] res = new int[len];
        for (int i = 0; i < len; i++) {
            res[i] = resList.get(i);
        }
 
        return res;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] indegree) {
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < adj.size(); i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> res = new ArrayList<>();
        while (!q.isEmpty()) {

            int u = q.peek();
            q.poll();
            res.add(u);

            for (int v : adj.get(u)) {
                indegree[v]--;

                if (indegree[v] == 0) {
                    q.offer(v);
                }
            }
        }

        // If cycle doesn't exist in graph return res else return empty list
        return res.size() == adj.size() ? res : new ArrayList<>();
    }
}
