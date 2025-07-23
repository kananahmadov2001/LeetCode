public class RedundantConn {
  public int[] findRedundantConnection(int[][] edges) {
    int[] parent = new int[edges.length + 1];

    for (int i = 0; i <= edges.length; i++) {
      parent[i] = i;
    }

    for (int[] edge : edges) {
      int u = edge[0];
      int v = edge[1];

      if (find(u, parent) == find(v, parent))
        return edge;
      union(u, v, parent);
    }

    return new int[0];
  }

  // finding the root parent of node x
  public int find(int x, int[] parent) {
    if (parent[x] != x)
      parent[x] = find(parent[x], parent);
    return parent[x];
  }

  // union the sets that contain x and y
  public void union(int x, int y, int[] parent) {
    int rootX = find(x, parent);
    int rootY = find(y, parent);
    if (rootX != rootY)
      parent[rootX] = rootY;
  }

}
