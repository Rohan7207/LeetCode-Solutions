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

        // Store this individual component info in map as Key: parent Values: indices of components
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            // Find root idx node of that component and add as values in list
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

            // Sort current component characters
            char[] chars = sb.toString().toCharArray();
            Arrays.sort(chars);

            sb.setLength(0); // clear existing content
            sb.append(chars);

            // Set this sorted characters in res using idx of indices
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

/*
    Brute Force:

        s = "dcab"  pairs = [[0, 3], [1, 2]]

                     ->    b c a d
                    / (0, 3)
            d c a b  
                    \ (1, 2)
                     ->     d a c b

        * Now at the first step only check which swap gives smalles lexicograph string it can be seen that first operation (0, 3) is smaller than question and 2nd operation string dacb (which is also smaller than question but 1st operation is smaller than 2nd). Leave 2nd branch and continue doing operation swaps on 1st operations(bcz we can do it any no.of times) i.e. and also keep check that we will not to return same string seen before using set.

                                     ->   d c a b  seen before cancel
                                    /(0, 3)
                     ->    b c a d                           -> d a c b (seen in 2nd operation)
                    / (0, 3)        \ (1, 2)                / (0, 3)
            d c a b                  ->   b a c d (better ans)
                    \ (1, 2)                                \ (1, 2)
                     ->     d a c b cancel                    -> b c a d (seen before) no more choices


    *** Check all possible strings using swap pairs and choose lexicographically smallest string.
        - But in this above approach has big problem that we need to generate to many strings, and perform swaps to many times. Which obviously gives TLE

    Ex: This gives something clue to optimal way
        s = "cba", pairs = [[0,1],[1,2]]

        * In this we can swap 0 and 1 c that is b and also we can swap 1 and 2 that is b and a, means c can go till index 1 but can't go to index 2, but when it comes to index 1 now it can move to 2.

        Means: If c can go to 1 then it can also go to index 2 bcz 1 and 2 are swappable
                (0 -> 1) , (1 -> 2) => (0 -> 2)  (Transitive Relationship) 
            * Means we can move any characters to any where freely in string.

            * Means if such relationship group exists in pair, it creates its own world where we can freely move all characters in that world, so we can form group of this pairs and simply sort them and get lexicographical string if it is transitive.

            c b a => Since there is transitive nature in pairs we can sort them => abc

        2nd Ex of leetcode:
            s = "dcab", pairs = [[0,3],[1,2],[0,2]]

            The groups are => 
                (0, 3)  (1, 2)  (0, 2)

                Firslty:
                    since we can swap 1 to 2, and 0 to 2, we can also swap 0 to 1
                    (1, 2) (0, 2) => (0, 1)
                    and since now 0 -> 1 and 0 -> 3 => 1 -> 3

                means every index is in one component
                    (0, 1, 2, 3) so we can swap entire string so return abcd.

    Ex: Now lets see how can we apply same in leetcode 1:
        s = "dcab", pairs = [[0,3],[1,2]]

           Components: 
            (0, 3) and (1, 2)

            => There is no connection transitively so it doesn't form combined component, means we cannot sort entire string.

            **-> But we can swap the single components as many times so,
                ** Take smallest lexicographical through sorting string formed from first component (0, 3) (d  b) => b d
                (1, 2) (c  a) => a c

            ** Now to form string, we know their original positions so, put b at 0th pos and d at 3rd pos and same goes for a and c.

                s = b a c d

    ** How to make this components, which can be done using DSU data structure.

            d  c  a  b
            {(0, 3), (1, 2)}

            First => 0  1  2  3
             (0, 3) form one component and set parent[3] = 0
                (0, 3)
             (1, 2) form component using union and set parent[3] = 1
                (1, 3)  and if there is possibility of forming component from (0, 3) and (1, 3) form them, but here we can't

    Story Points:
        1. DSU  -> Should form compenents, use path by rank/ path compression
        2. Component characters sort them
            Compoent, store indices of this

        2. Assign sorted characters using indices.

    ** We can use map to store components indices

        map => key - Group id(parent of that component) , Value - int[] indices present in that component
*/