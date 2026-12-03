class Solution {

    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree
    ) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            order.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (order.size() != graph.size()) {
            return new ArrayList<>();
        }

        return order;
    }

    public int[] sortItems(
        int n,
        int m,
        int[] group,
        List<List<Integer>> beforeItems
    ) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree);

        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree);

        if (groupOrder.size() != m ||
            itemOrder.size() != n) {
            return new int[0];
        }

        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupItems.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupItems.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }
}