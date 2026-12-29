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

/*
T.C = We are visiting 2 ^ n states, and everytime we are visiting node and its child means v + E
        => O(2 ^ n * (n + E)), where E = n * (n - 1) / 2, means it goes n ^ 2
        => O(2 ^ n * (n + n ^ 2)) where n ^ 2 is bigger term
        O(2 ^ n * n ^ 2) which is accepted bcz n is small upto 22.

S.C = O(2 ^ n)
*/

/*
    Each node has an associated score given in an array score, where score[i] represents the score of node i.

    We must process the nodes in a valid topological order. Each node is assigned a 1-based position in the processing order.

    The profit is calculated by summing up the product of each node's score and its position in the ordering. sum += position in topoOrder * node's score

    Return the maximum possible profit achievable with an optimal topological order.

    
    Input: n = 3, edges = [[0,1],[0,2]], score = [1,6,3]   graph =   0
                                                  0 1 2             /  \ 
                                                                   1    2

        Possible topological order are:
            0 -> 1 -> 2
              score => 1(position) * 1(score) + 2 * 6 + 3 * 3
                    => 1 + 12 + 9
                    => 22

            0 -> 2 -> 1
              score => 1 * 1 + 2 * 3 (bcz at 2nd position in array it is 3) + 3 * 6
                    => 1 + 6 + 18
                    => 25

        Note: 1 <= n == score.length <= 22, the constraints are given specifically so it may hint to something lets come to this afterwards.

     Ex:  n = 3, edges = [[0,1],[0,2]], core = [1,6,3]   graph =   0
                                                0 1 2             /  \ 
                                                                   1    2

        Possible topological order are:
          pos 1    2    3       
          sco 1    6    3
        1.    0 -> 1 -> 2

        2.    0 -> 2 -> 1
          pos 1    2    3
          sco 1    3    6

        The second sum was maximum bcz we kept the maximum score value in end so that it can be multiplied by higher position order to get maximum value. So to get maximum sum greedily try to keep the maximum scores in the end.

        Putting  max score nodes as later as possible???
        - This greedy method would fail, lets see it with example,
            Note there can be disconnected graphs also
            n = 4  score = {5, 0, 100, 3}

                0       3
               / \
              1   2

              Order:
              1. 3 -> 0 -> 1 -> 2 : 3 * 1 + 5 * 2 + 0 * 3 + 100 * 4 => 413

              2. 0 -> 1 -> 3 -> 2 : 5 * 1 + 0 * 2 + 3 * 3 + 100 * 4 => 414

            * The first order was placed according to greddy approach, we kept 3 node's score 3 at beg and node 0's 5 in next to greedily get max.

            * The second order gives the maximum value though we have kept, the max score 5 before node 3's score 3. So greedy approach is not applicable here.

        ** So we have to explore every possible indegree 0 nodes, like for above ex, when we visit node 0, we make its children 1, 2 indegree as 0, now we have two nodes to put 1 and 2, but we don't know which order can give maximum value so try out both nodes 1 and 2 which is recursion approach.
        * But there is one challenge in this like, suppose we have taken node 1, now we need decrement children's indegree, and we should'nt visit the node which have already visited in that recursive path like, for node 1 path, we have visited 0 and 1, now remaining to vis is 2, and for path 2, we have visited 0 and 2, we have to only process node 1.
        ** So everytime we must keep the information that if we are current node, what nodes we have visited already in this recursive path. This information should be passed in recursion call by taking boolean array vis, which marks whether node as been is visited or not. 

        ** But taking vis array is also a problem bcz, since in each path vis array will change how can we memoize it. Bcz we can't memoize a array. So then what should we do, so when we came to this problem we should think of using BitMask DP.

        Bitmask DP: When a problem asks you to track which items from small set have chosen, you can pack that information into a single integer - each bit is one item, This lets you use a mask as a DP state.

            idea                Ex
         Mask a subset          mask = 001011  -> items 0, 1, and 3 are picked
         Add an item            mask | (1 << i)
         Check an item          mask & (1 << i)
         Everything covered     mask == (1 << n) - 1

         Rule of thumb: If n < 20 and you need to rememeber which elements are used, think bitmask DP

        ** What we need to achieve is, in recursive path at any node we need to know which nodes are visited already in that path, to do we can use boolean array or set but we can't memoize. So to achieve this type of conditions we use BitMask DP and in problem it is defined in constraint that n = 22 which is rule of thumb defined which is near to 20.

        How to apply Bitmask DP in problem:
         * It is simple, instead of storing vis info in array, use single variable mask.
         * To represent nodes visted instead of taking array use a simple mask.

            The idea is since the nodes are labeled from 0 to n - 1. We take bit representation that many bits. For n = 2

             n = 0  0  0        mask = 0
                 2  1  0

                - Where each bit represents the visited state of each node, and whenever node is visited we make that as set bit(1).

            So in recursion we have to pass only mask,
            solve(mask);
             at recusion path, mask = 1 0 1, this means 0th and 2nd node are visited, so next we have to vis only node 1  and alse we should ensure that it's indegree is 0 to get correct topo order.
             * There can be option while traversing unvisited 0 indegree values, like suppose 
             mask = 0  0  1  0  1
                Suppose 1 and 4th node indegree is 0, now we have option, so we have to consider both possibilities and try both nodes and find maximum sum.

            * To calculate sum, we also need pos of that node, but instead of passing that as other argument, we can get that info from mask only, like if mask = 00101, means 0 and 2 are visited, 0, 2, so when we traverse using node 1 we can know its position as 3 using no.of set bits. So, to know the position of node 1 when we take it in account
                count = no.of set bits in mask => 2
                pos = count + 1 => 3 which is correct.

        Story to code:
            n = 3, edges = [(0, 1), (0, 2)]  score = [1, 6, 3]

            Find indegree = {0, 1, 1}

            // Also pass indegree, score
            solve(mask = 0) {
                int count = Integer.bitCount(mask);

                // Next node position to be visited which is used in sum calculation
                int pos = count + 1;
                int maxProfit = INT_MIN;

                // Try every possible nodes with unvisited means they are not set bit and their indegree must be 0.
                for(int i = 0; i < n; i++) {
                    // Check whether ith node bit is set or not
                    if(mask & (1 << i)) {
                        continue;  // this ith node is visited means it is set bit
                    }

                    // Skip if indegree is not 0
                    if(indegree[i] != 0) {
                        continue;
                    }

                    // visit ith node by set its ith bit as set bit (1) and decrement ith node's children indegrees.
                    for(int child : adj[i]) {
                        indegree[child]--;
                    }

                    // Set ith node as visited by making ith bit in mask as set bit
                    maxProfit = max(maxProfit, (score[i] * pos (curr node)) + 
                                                        solve(mask | (1 << i)));

                    // Backtrack or undo the changes of indegree back since we have to visit next node in for loop by incrementing the curr nodes child
                    for(int child : adj[i]) {
                        indegree[child]++;
                    }
                }

                return maxProfit;

        Memoization: There is only one value that changes that is mask
            mask => If there are n nodes and n bit mask then maxValue of it is 2 ^ n - 1. n = 22 where 2 ^ 22 is upto 10 ^ 6.
            memo[2 ^ n]

            // Base case: If we have visited all nodes, if there are n bits and all are sets then its value is 2 ^ n - 1. For ex n = 3, 1 1 1, it is 7, 2 ^ 3 - 1 = 7
            if(mask == 2 ^ n - 1 or (1 << n) - 1) {
                return 0;
            }

            if(memo[mask] != -1) return memo[mask];


        Note: We can also represent the indegree values as single mask using Bit masking            
*/