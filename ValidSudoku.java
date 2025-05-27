import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {

  public static void main(String[] args) {
    char[][] board = { { '5', '3', '.', '.', '7', '.', '.', '.', '.' },
        { '6', '.', '.', '1', '9', '5', '.', '.', '.' },
        { '.', '9', '8', '.', '.', '.', '.', '6', '.' },
        { '8', '.', '.', '.', '6', '.', '.', '.', '3' },
        { '4', '.', '.', '8', '.', '3', '.', '.', '1' },
        { '7', '.', '.', '.', '2', '.', '.', '.', '6' },
        { '.', '6', '.', '.', '.', '.', '2', '8', '.' },
        { '.', '.', '.', '4', '1', '9', '.', '.', '5' },
        { '.', '.', '.', '.', '8', '.', '.', '7', '9' } };

    ValidSudoku VS = new ValidSudoku();
    boolean result = VS.isValidSudoku(board);
    System.out.println("Answer is " + result);
  }

  public boolean isValidSudoku(char[][] board) {
    int rows = 9;
    int columns = 9;
    int boxes = 9;
    boolean result = true;

    for (int i = 0; i < rows; i++) {
      Set<Character> seen = new HashSet<>();
      for (int j = 0; j < 9; j++) {
        if (board[i][j] == '.')
          continue;
        if (seen.contains(board[i][j]))
          return false;
        seen.add(board[i][j]);
      }
    }

    for (int i = 0; i < columns; i++) {
      Set<Character> seen = new HashSet<>();
      for (int j = 0; j < 9; j++) {
        if (board[j][i] == '.')
          continue;
        if (seen.contains(board[j][i]))
          return false;
        seen.add(board[j][i]);
      }
    }

    for (int i = 0; i < boxes; i++) {
      Set<Character> seen = new HashSet<>();
      for (int j = 0; j < 3; j++) {
        for (int k = 0; k < 3; k++) {
          int row = (i / 3) * 3 + j;
          int column = (i % 3) * 3 + k;
          if (board[row][column] == '.')
            continue;
          if (seen.contains(board[row][column]))
            return false;
          seen.add(board[row][column]);
        }
      }
    }
    return result;
  }

  // ------------ More Optimized Approach
  /*
   * public boolean isValidSudoku(char[][] board) {
   * boolean[][] rows = new boolean[9][9];
   * boolean[][] cols = new boolean[9][9];
   * boolean[][] boxes = new boolean[9][9];
   * 
   * for (int i = 0; i < 9; i++) {
   * for (int j = 0; j < 9; j++) {
   * char ch = board[i][j];
   * if (ch == '.')
   * continue;
   * 
   * int num = ch - '1'; // convert '1'-'9' to 0-8
   * int boxIndex = (i / 3) * 3 + (j / 3);
   * 
   * if (rows[i][num] || cols[j][num] || boxes[boxIndex][num]) {
   * return false;
   * }
   * 
   * rows[i][num] = true;
   * cols[j][num] = true;
   * boxes[boxIndex][num] = true;
   * }
   * }
   * 
   * return true;
   * }
   */

}
