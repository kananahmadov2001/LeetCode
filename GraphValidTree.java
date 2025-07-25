import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GraphValidTree {
  public boolean validTree(int n, int[][] edges) {

    // edge case: n nodes in a any graph/tree means n-1 edges
    if (edges.length != (n - 1))
      return false;

    // step 1: build the adjacency list
    Map<Integer, List<Integer>> graph = new HashMap<>();
    for (int i = 0; i < n; i++) {
      graph.put(i, new ArrayList<>());
    }
    for (int[] edge : edges) {
      graph.get(edge[0]).add(edge[1]);
      graph.get(edge[1]).add(edge[0]);
    }

    // step 2: build a set track visited nodes
    Set<Integer> visited = new HashSet<>();
    if (!dfs(0, -1, graph, visited))
      return false;
    return visited.size() == n;
  }

  private boolean dfs(int node, int parent, Map<Integer, List<Integer>> graph, Set<Integer> visited) {
    if (visited.contains(node))
      return false;
    visited.add(node);

    for (int neighbor : graph.get(node)) {
      if (neighbor == parent)
        continue;
      if (!dfs(neighbor, node, graph, visited))
        return false;
    }
    return true;
  }

}
