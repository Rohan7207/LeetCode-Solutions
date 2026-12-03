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

/*
    It is graph related problem where we need to use topological sorting, let's see how it came in picture.

    Return a sorted list of the items such that:
       - The items that belong to the same group are next to each other in the sorted list.(A group can be in any order a,b,c or b,c,a)
       - There are some relations between these items where beforeItems[i] is a list containing all the items that should come before the i-th item in the sorted array (to the left of the i-th item).

    Ex:
        n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]

        * Add respective items in their groups and if group doesn't exist make seperate group
        Groups:
         G0 = 3, 4, 6
         G1 = 2, 5
         G2 = 0
         G3 = 1
         G7 = 7

        ** Now lets form list of items using beforeItems based on given input
            6       1  5    2  3  4 0 7   where 0 and 7 canbe placed at last or at first.

        ** But is this correct final ans no bcz we need G0=3,4,6 together in the list and same goes for other group.

        ** Means we have to do both Items Ordering from beforeItems, and Group Ordering from groups formed

    Item Ordering: 
                       0   1   2   3   4    5  6  7 
        beforeItems = [[],[6],[5],[6],[3,6],[6],[],[]]

        At index 0: There is no dependency

                0

        At index 1: There is dependency that 6 should come before 1, this is what we do in Topological sorting where we traverse nodes based on this order only.

                  > 1  
            0    /
                6

        At index 2: There is dependency that 5 should come before 2, 

                  > 1       > 2
            0    /         /
                6         5

        At index 3: There is dependency that 6 should come before 3, 

                  > 1           > 2
            0    /             /
                6  -> 3       5

        At index 4: There is dependency that 3, 6 should come before 4, 

                  > 1           > 2
            0    /             /
                6  -> 4       5
                 \  /
                  >3

        At index 5: There is dependency that 6 should come before 5, 

                  > 1           > 2
            0    / _________    /
                6 / -> 4    \> 5
                 \  /
                  >3

        At index 6 and 7: There is no dependency

                  > 1           > 2 
            0    / _________    /       7
                6 / -> 4    \> 5
                 \  /
                  >3

        * To remove topological sort where we need only indegree of items and graph of this items to topological function which returns list of order in which we must keep ans.
            The indegree = {0, 1, 1, 1, 2, 1, 0, 0}


            The list returned by topological sort would be(print based on no.of indegrees 0 first):
            Item Order =  {0 6 7 3 5 1 4 2}  (where this order can be in multiple ways)

        * But only item order is not enough for this bcz we need group items to be together, so we can remove the group ordering using topological where we send group graph and its indegree.

    - Lets see how to make graph of groups and its indegree:
        beforeItems = [[],[6],[5],[6],[3,6],[6],[],[]]

        Table for easy view:
            item        before      Group
             0           {}           2  
             1           {6}          3  
             2           {5}          1  
             3           {6}          0  
             4           {3, 6}       0  
             5           {6}          1  
             6           {}           0
             7           {}           4

        * There are 5 groups: The rule to make graph, for each item in table ask that is there any item to come before you, if not skip it. If yes the ask its beforeItem that which group it belongs than mark as that beforeItem group should come before current group item
         
          - At item 0: no before item skip.
          - At item 1: It should come before 6, ask 6 which groups belongs to it is of 0 group that means group 0 should come before group 3 so add this in graph,  0 -> 3

                0       1
                |
             2  |        4
                \>
                 3  
            - At item 1: It should come before 5, ask 6 which groups belongs to it is of 1 group since both belongs to one group no need to add edge.
                0       1
                |
             2  |        4
                \>
                 3  

            - At item 3: It should come before 6, ask 6 which groups belongs to it is of 0 group since both belongs to one group no need to add edge.

                0       1
                |
             2  |        4
                \>
                 3   

            - At item 4: It should come before 3, 6, ask 6 which groups belongs to it is of 0 group and ask 4 it is also belongs to 0th group, since 3 belongs to one group no need to add edge.

                0       1
                |
             2  |        4
                \>
                 3   

            - At item 5: It should come before 6, ask 6 which groups belongs to it is of 0 group we should write group 0 before group 1. 0 -> 1

                0 -----> 1
                |
             2  |        4
                \>
                 3   

            At item 6 and 7: there are no before items leave as it is.

            Group graphs: 
                0 -----> 1
                |
             2  |        4
                \>
                 3   

             Indegree of group graph: {0, 1, 0, 1, 0}

            ** Send it in topologicalSort(groupGraph, groupInDegree)

                GroupOrder = {0, 2, 4, 1, 3}

        Both orders:  Ask each item that to which group it belongs to and add it in that group

            GroupOrder = {0,        2,   4,  1,     3}
                         {6, 3, 4}  {0}  {7} {5, 2} {1}   => This is our required ans

            Item Order = {0 6 7 3 5 1 4 2}

            Ans => {6, 3, 4, 0, 7, 5, 2, 1}  and there canbe multiple answers.

    Story Points:
        1. Item graph, itemIndegree
        2. Group graph, groupIndegree
        3.  get itemOrder  , both canbe get through topological sorting
                groupOrder 
        4. Iterate on itemOrder and append in group order
*/