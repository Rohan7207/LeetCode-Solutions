class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        // Build adjacency list, indegree and outdegree of graph
        for(int[] pair : pairs) {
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

        // Start the dfs
        List<Integer> eulerPath = new ArrayList<>();
        
        dfs(startNode, adj, eulerPath);

        // Reverse the eulerPath to get correct order and build result
        Collections.reverse(eulerPath);

        int[][] res = new int[n][2];
        for(int i = 0; i < eulerPath.size() - 1; i++) {
            res[i][0] = eulerPath.get(i);
            res[i][1] = eulerPath.get(i + 1);
        }

        return res;
    }

    private void dfs(int curr, Map<Integer, List<Integer>> adj, List<Integer> eulerPath) {
        
        List<Integer> neighbours = adj.get(curr);

        while(neighbours != null && !neighbours.isEmpty()) {
            int neigh = neighbours.remove(neighbours.size() - 1);

            dfs(neigh, adj, eulerPath);
        }

        eulerPath.add(curr);
    }
}

/*
    Iterative dfs using st
    class Solution {
        public int[][] validArrangement(int[][] pairs) {
            int n = pairs.length;
            Map<Integer, List<Integer>> adj = new HashMap<>();
            Map<Integer, Integer> inDegree = new HashMap<>();
            Map<Integer, Integer> outDegree = new HashMap<>();

            // Build adjacency list, indegree and outdegree of graph
            for(int[] pair : pairs) {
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

            // Start the dfs
            List<Integer> eulerPath = new ArrayList<>();
            Stack<Integer> st = new Stack<>();
            st.push(startNode);

            while(!st.isEmpty()) {
                int curr = st.peek();

                List<Integer> neighbours = adj.get(curr);

                if(neighbours != null && !neighbours.isEmpty()) {
                    int neigh = neighbours.remove(neighbours.size() - 1);

                    st.push(neigh);
                } else {
                    eulerPath.add(curr);
                    st.pop();
                }
            }

            // Reverse the eulerPath to get correct order and build result
            Collections.reverse(eulerPath);
            int[][] res = new int[n][2];
            for(int i = 0; i < eulerPath.size() - 1; i++) {
                res[i][0] = eulerPath.get(i);
                res[i][1] = eulerPath.get(i + 1);
            }

            return res;
        }
    }

*/

/*
    This problem is related to Euler Path Graph, lets see how it is related to answer this questions.

    1. How is this problem related to Euler??
    2. What is it asking from us??
    3. How to find Euler Path?? (Use Hierholzer's Algorithm)


    Ex: pairs = [[5,1],[4,5],[11,9],[9,4]]  Output: [[11,9],[9,4],[4,5],[5,1]]

        Lets see how to calculate ans:
        At each index ask whether we have seen end index ele as start ele in previous if yes join or else write seperate

        at idx = 0:   5 -- 1
        at idx = 1:   Since last ele 5 is present as start ele in previous so,

                    4 -- 5 -- 1

        at idx = 2: 9 is not present, write seperate

                    4 -- 5 -- 1

                    11 -- 9

        at idx = 3: 4 and 9 are present as start in previous

                    9 -- 4 -- 5 -- 1
                      \
                        \ 
                    11 -- 9


            which is => 11 -- 9 -- 4 -- 5 -- 1
                        (11,9) (9,4) (4,5) (5,1)  

    ** This means we have to traverse in particular fashion to get above order. Means we have to find correct starting point to find correct traversal.

    ** In this problem
        - Find correct starting point.
        - Need to visit each edge only once as it is followed above order.
    ** Means we have to find Euler path, and question tells that there is valid arrangement means there exists a Euler path means question gurantees Euler Graph, if it would not then we would need to check whether given graph is Euler Graph or not, As question gurantees there is valid arrangement means there is Euler path means it is Euler Graph.

    ** In above order, we only go from 11 to 9, 9 to 4 only and so on, so it is a Directed Graph.

    Ex: {{1,2}, {1, 3}, {2,1}}

        1 -- 2 -- 1 -- 3

        Output: {{1, 2}, {2, 1}, 1, 3}

        Graph:
                   ---
                 </    \ 
                1 ---> 2
                 \
                  \>
                    3

        * If we follow above output order, in graph we only traverse each edge only once, means all edges are visited only once which suggest Euler path.

    **** How to remove starting node of Euler path which helps to find this path?

        Start(E.P) => If it is directed graph,
            * Take indegree and outdegree of a graph.
            * If any node satisfies this condition then it is starting node of Euler path
                if(outdegree[x] - indegree[x] == 1) {
                    startIdx = x;
                }

            Note: For info keep in mind that,
                if(indegree[x] - outdegree[x] == 1) {
                    endIdx = x;
                }

    ** Hierholzer's Algorithm:
      1. Build adjacency list -> Make graph
      2. Build indegree and outdegree
      3. Find the startNode of EulerPath.
      4. Store the Path order in int[] eulerPath.

      Ex: {(5, 1), (4, 5), (11, 9), (9, 4)}

        adj => 5 -> {1}             
               4 -> {5}             
               11 -> {9}
               9  -> {4}

        Graph => 
               --> 5 ---> 1
              /
             4
              <--
                 \
                   9 <--- 11

        * Since we already know starting node of Euler path, start from that node in graph, in above graph starting is 11 bcz indegree - outdegree => 1 - 0 == 1.
        * When we have start node, to get Euler path we just need to traverse the graph from that node, and to traverse we can dfs since it goes in neighbours depth. And the Hierholzer's algorithm also states that only, find start node and traverse from that start node using dfs to find Euler Path.

        DFS on graph:
            11 -> 9 -> 4 -> 5 -> 1  => traversal is done recusively and form the ans.

        Dry Run:
            pairs = [[5,1],[4,5],[11,9],[9,4]]

            adj => 5 -> {1}             
                   4 -> {5}             
                   11 -> {9}
                   9  -> {4}
                        
                        1  4  5  9  11  
            indegree =  1  1  1  1  0
            outdegree = 0  1  1  1  1

            By seeing above two arrays, we can say start = 11 and end = 1 by conditions above and all remaining nodes values will be same to each other.

            * To traverse we can use stack or dfs recusively.

            at node start = 11, curr = st.peek() = 11           
                                                                11
                                                            
            * Ask whether 11 is end node or has a neighbour then add in stack
                                                                9       
                                                                11

                curr = st.peek() => 9, neigh of 9 is 4 add it
                                                                4
                                                                9       
                                                                11

                curr = st.peek() => 4, neigh of 4 is 5 add it
                                                                5
                                                                4
                                                                9       
                                                                11

                curr = st.peek() => 4, neigh of 5 is 1 add it
                                                                1
                                                                5
                                                                4
                                                                9       
                                                                11 

                curr = st.peek() => 1, no neigh so stop. now pop since we have got Euler path.

            path = {1, }
            When we pop 5, ask whether 5 as neigh yes it is 1 but that would hive same st res, so at adding part of stack we need remove that edge from adj, and Euler path aslo states that we need visit edge only once.

            ** While adding the into stack remove the curr ele from adj like,

            st = 

                  11

                curr = 11 -> neigh = 9 add and remove 9 11 -> 9 from 11 arraylist
                    9    
                    11
            * Do same for all.

            path = {1, 5, 4 , 9, 11}
            * To get Euler Path reverse the above to get correct order.
            path = {11, 9, 4, 5, 1}

            To get pair
            {(11, 9), (9, 4), (4, 5), (5, 1)}  forming pair of i and i + 1.

            T.C = O(V + E), it is of DFS
            S.C = O(V + E)
*/