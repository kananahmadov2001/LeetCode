import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class NumConnectedComp {
  public int countComponents(int n, int[][] edges) {
    // Step 1: Build the graph as an adjacency list
    Map<Integer, List<Integer>> graph = new HashMap<>();
    for (int i = 0; i < n; i++) {
      graph.put(i, new ArrayList<>());
    }
    for (int[] edge : edges) {
      graph.get(edge[0]).add(edge[1]);
      graph.get(edge[1]).add(edge[0]); // undirected
    }

    // Step 2: Track visited nodes
    Set<Integer> visited = new HashSet<>();
    int count = 0; // connected components

    // Step 3: DFS from every unvisited node
    for (int i = 0; i < n; i++) {
      if (!visited.contains(i)) {
        dfs(i, graph, visited);
        count++; // new component found
      }
    }

    return count;
  }

  private void dfs(int node, Map<Integer, List<Integer>> graph, Set<Integer> visited) {
    visited.add(node);
    for (int neighbor : graph.get(node)) {
      if (!visited.contains(neighbor)) {
        dfs(neighbor, graph, visited);
      }
    }
  }
}
