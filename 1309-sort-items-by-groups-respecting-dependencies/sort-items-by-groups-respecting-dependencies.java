import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[totalGroups];

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];

            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                int prevGroup = group[prev];

                if (prevGroup != currGroup &&
                    groupGraph.get(prevGroup).add(currGroup)) {
                    groupIndegree[currGroup]++;
                }
            }
        }

        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, totalGroups);

        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();

        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item],
                k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;

        for (int grp : groupOrder) {
            List<Integer> items = groupedItems.get(grp);

            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(
        List<? extends Collection<Integer>> graph,
        int[] indegree,
        int nodeCount) {

        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < nodeCount; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);

            for (int v : graph.get(u)) {
                if (--indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return order;
    }
}