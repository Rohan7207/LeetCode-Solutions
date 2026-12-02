// Problem: Smallest String With Swaps
// Link: https://leetcode.com/problems/smallest-string-with-swaps/?envType=daily-question&envId=2026-12-02
// Difficulty: Medium

// Approach: DSU + Connected Components + Sorting
//
// 1. Initially, consider every index as an individual component.
//    Initialize parent[i] = i.
//
// 2. Process every pair [a, b] and perform union(a, b).
//    This connects indices that can directly or indirectly
//    swap their characters.
//
// 3. After processing all pairs, indices having the same
//    DSU root belong to the same connected component.
//
// 4. Use a HashMap to group indices:
//    Key    -> Component root
//    Value  -> List of indices belonging to that component.
//
// 5. For every component:
//    - Collect characters from the original string at its indices.
//    - Sort these characters in ascending order.
//    - Place the sorted characters back at the component's
//      corresponding indices.
//
// 6. Since indices are stored in ascending order and characters
//    are sorted, the smallest character goes to the smallest index.
//
// 7. Convert the result character array into a String and return.

// Time Complexity: O(P * α(n) + n * α(n) + n log n)
//                  = O((P + n) * α(n) + n log n)
//
// Space Complexity: O(n)
// - DSU parent and rank arrays: O(n).
// - HashMap and component index lists: O(n).
// - Result character array: O(n).
// - Temporary character arrays: O(n) overall at peak.


class Solution {

    private int[] parent;
    private int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        rank = new int[n];

        // Form the components of transitive pairs
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] res = new char[n];
        for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
            Integer root = entry.getKey();
            List<Integer> indices = entry.getValue();

            // Add current component indices in sb
            StringBuilder sb = new StringBuilder();
            for (Integer idx : indices) {
                sb.append(s.charAt(idx));
            }

            char[] chars = sb.toString().toCharArray();
            Arrays.sort(chars);

            sb.setLength(0); // clear existing content
            sb.append(chars);

            for (int k = 0; k < indices.size(); k++) {
                int idx = indices.get(k);

                res[idx] = sb.charAt(k);
            }
        }
        
        return new String(res);
    }

    private int find(int x) {
        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (rank[rootX] > rank[rootY]) {
            parent[rootY] = parent[rootX];
        } else if (rank[rootX] < rank[rootY]) {
            parent[rootX] = parent[rootY];
        } else {
            parent[rootX] = parent[rootY];
            rank[rootY]++;
        }
    }
}
