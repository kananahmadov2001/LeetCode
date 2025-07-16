import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NQueens {
  public Set<Integer> column = new HashSet<>();
  public Set<Integer> positiveDiagonal = new HashSet<>();
  public Set<Integer> negativeDiagonal = new HashSet<>();
  public List<List<String>> result = new ArrayList<>();

  public List<List<String>> solveNQueens(int n) {
    char[][] board = new char[n][n];
    for (char[] row : board)
      Arrays.fill(row, '.');
    backtrack(0, n, board);
    return result;
  }

  public void backtrack(int r, int n, char[][] board) {
    // base case
    if (r == n) {
      List<String> copy = new ArrayList<>();
      for (char[] row : board) {
        copy.add(new String(row));
      }
      result.add(copy);
      return;
    }

    for (int c = 0; c < n; c++) {
      if (column.contains(c) || positiveDiagonal.contains(r + c) || negativeDiagonal.contains(r - c)) {
        continue;
      }
      column.add(c);
      positiveDiagonal.add(r + c);
      negativeDiagonal.add(r - c);
      board[r][c] = 'Q';
      backtrack(r + 1, n, board);
      column.remove(c);
      positiveDiagonal.remove(r + c);
      negativeDiagonal.remove(r - c);
      board[r][c] = '.';
    }

  }

}
