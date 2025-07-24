public class WallsAndGates {

  // DFS (backtracking approach)
  public void islandsAndTreasure(int[][] grid) {
    int m = grid.length;
    int n = grid[0].length;

    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (grid[i][j] == 0) {
          dfs(grid, i, j, 0);
        }
      }
    }
  }

  private void dfs(int[][] grid, int row, int col, int dist) {
    int m = grid.length;
    int n = grid[0].length;

    if (row < 0 || row >= m || col < 0 || col >= n || grid[row][col] < dist)
      return;

    grid[row][col] = dist;

    // Recurse in all 4 directions
    dfs(grid, row + 1, col, dist + 1);
    dfs(grid, row - 1, col, dist + 1);
    dfs(grid, row, col + 1, dist + 1);
    dfs(grid, row, col - 1, dist + 1);
  }
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
// there is also multi-source BFS approach:
/*
 * public void islandsAndTreasure(int[][] grid) {
 * Queue<int[]> q = new LinkedList<>();
 * 
 * int m = grid.length;
 * int n = grid[0].length;
 * 
 * for (int i = 0; i < m; i++) {
 * for (int j = 0; j < n; j++) {
 * if (grid[i][j] == 0) {
 * q.add(new int[] { i, j });
 * }
 * }
 * }
 * 
 * if (q.size() == 0)
 * return;
 * 
 * int[][] dirs = { { -1, 0 }, { 0, -1 }, { 1, 0 }, { 0, 1 } };
 * 
 * // Main Step: BFS from all gates simultaneously
 * while (!q.isEmpty()) {
 * int[] node = q.poll(); // current cell
 * int row = node[0];
 * int col = node[1];
 * 
 * // Check all 4 directions
 * for (int[] dir : dirs) {
 * int r = row + dir[0];
 * int c = col + dir[1];
 * 
 * // Skip if out of bounds or not an empty room
 * if (r >= m || c >= n || r < 0 || c < 0 ||
 * grid[r][c] != Integer.MAX_VALUE) {
 * continue;
 * }
 * 
 * // Set distance of this empty room to gate + 1
 * grid[r][c] = grid[row][col] + 1;
 * 
 * // Add this new position to the queue for further BFS
 * q.add(new int[] { r, c });
 * }
 * }
 * }
 * 
 */