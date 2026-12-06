import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDeg.merge(u, 1, Integer::sum);
            inDeg.merge(v, 1, Integer::sum);
        }

        int start = pairs[0][0];
        for (int node : graph.keySet()) {
            if (outDeg.getOrDefault(node, 0) - inDeg.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        List<int[]> path = new ArrayList<>();
        dfs(start, graph, path);
        Collections.reverse(path);

        return path.toArray(new int[path.size()][]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> graph, List<int[]> path) {
        Deque<Integer> neighbors = graph.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.removeFirst();
            dfs(v, graph, path);
            path.add(new int[]{u, v});
        }
    }
}
