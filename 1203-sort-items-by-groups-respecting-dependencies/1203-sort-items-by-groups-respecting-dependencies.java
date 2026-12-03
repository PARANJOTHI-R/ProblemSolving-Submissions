class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupId];

        // Build graphs
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {

                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        List<Integer> itemOrder =
                topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        List<Integer> groupOrder =
                topoSort(groupGraph, groupIndegree, groupId);

        if (groupOrder.size() != groupId) {
            return new int[0];
        }

        // Group items according to item topo order
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();

        for (int item : itemOrder) {
            groupToItems
                    .computeIfAbsent(group[item], k -> new ArrayList<>())
                    .add(item);
        }

        List<Integer> answer = new ArrayList<>();

        for (int g : groupOrder) {
            answer.addAll(
                    groupToItems.getOrDefault(g, new ArrayList<>())
            );
        }

        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = answer.get(i);
        }

        return res;
    }

    private List<Integer> topoSort(List<List<Integer>> graph,
                                   int[] indegree,
                                   int size) {

        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!q.isEmpty()) {
            int node = q.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return order;
    }
}
