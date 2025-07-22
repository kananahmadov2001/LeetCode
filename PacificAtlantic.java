import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PacificAtlantic {
  public List<List<Integer>> pacificAtlantic(int[][] heights) {
    int rows = heights.length;
    int cols = heights[0].length;
    boolean[][] pacific = new boolean[rows][cols];
    boolean[][] atlantic = new boolean[rows][cols];
    // dfs implementation
    for (int i = 0; i < rows; i++) {
      dfs(heights, i, 0, pacific, heights[i][0]);
      dfs(heights, i, cols - 1, atlantic, heights[i][cols - 1]);
    }
    for (int j = 0; j < cols; j++) {
      dfs(heights, 0, j, pacific, heights[0][j]);
      dfs(heights, rows - 1, j, atlantic, heights[rows - 1][j]);
    }

    // building the result arraylist
    List<List<Integer>> result = new ArrayList<>();
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        if (pacific[r][c] && atlantic[r][c]) {
          result.add(Arrays.asList(r, c));
        }
      }
    }
    return result;
  }

  // dfs for marking reachable cells
  private void dfs(int[][] heights, int r, int c, boolean[][] visited, int prevHeight) {
    if ((r < 0) || (c < 0) || (r >= heights.length) || (c >= heights[0].length) || (visited[r][c])
        || (heights[r][c] < prevHeight))
      return;

    visited[r][c] = true;

    // up, down, left, right)
    dfs(heights, r + 1, c, visited, heights[r][c]);
    dfs(heights, r - 1, c, visited, heights[r][c]);
    dfs(heights, r, c + 1, visited, heights[r][c]);
    dfs(heights, r, c - 1, visited, heights[r][c]);
  }
}
