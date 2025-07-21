public class NumIslands {
  public int numIslands(char[][] grid) {
    int numRows = grid.length;
    int numCols = grid[0].length;
    int count = 0;

    for (int i = 0; i < numRows; i++) {
      for (int j = 0; j < numCols; j++) {
        if (grid[i][j] == '1') {
          count++;
          // call the dfs
          dfs(grid, i, j);
        }
      }
    }
    return count;
  }

  public void dfs(char[][] grid, int i, int j) {
    int numRows = grid.length;
    int numCols = grid[0].length;

    if (i < 0 || j < 0 || i >= numRows || j >= numCols || grid[i][j] != '1') {
      return;
    }

    grid[i][j] = '0';

    dfs(grid, i - 1, j);
    dfs(grid, i, j + 1);
    dfs(grid, i + 1, j);
    dfs(grid, i, j - 1);
  }
}
