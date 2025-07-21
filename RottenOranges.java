import java.util.LinkedList;
import java.util.Queue;

public class RottenOranges {
  public int orangesRotting(int[][] grid) {
    Queue<int[]> queue = new LinkedList<>(); // storing [row, col, time]
    int freshCount = 0;

    // first : initialize queue with all rotten oranges and count fresh ones
    for (int i = 0; i < grid.length; i++) {
      for (int j = 0; j < grid[0].length; j++) {
        if (grid[i][j] == 2) { // rotten orange
          queue.offer(new int[] { i, j, 0 });
        } else if (grid[i][j] == 1) { // fresh orange
          freshCount++;
        }
      }
    }

    int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } }; // down, up, left, right
    int mins = 0;

    // now, implement BFS to rot all reachable fresh oranges
    while (!queue.isEmpty()) {
      int[] cur = queue.poll(); // current orange info
      int currentRow = cur[0];
      int currentCol = cur[1];
      int currentTim = cur[2];
      mins = Math.max(mins, currentTim); // update minutes

      for (int[] dir : directions) {
        int newRow = currentRow + dir[0];
        int newCol = currentCol + dir[1];
        if (newRow >= 0 && newCol >= 0 && newRow < grid.length && newCol < grid[0].length
            && grid[newRow][newCol] == 1) {
          grid[newRow][newCol] = 2;
          freshCount--;
          queue.offer(new int[] { newRow, newCol, currentTim + 1 });
        }
      }
    }

    if (freshCount == 0)
      return mins;
    return -1;

  }
}
