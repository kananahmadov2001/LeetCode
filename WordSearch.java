class WordSearch {

  private int ROWS;
  private int COLUMNS;

  public boolean exist(char[][] board, String word) {
    ROWS = board.length;
    COLUMNS = board[0].length;
    for (int i = 0; i < ROWS; i++) {
      for (int j = 0; j < COLUMNS; j++) {
        if (helper(board, word, i, j, 0)) {
          return true;
        }
      }
    }
    return false;
  }

  public boolean helper(char[][] board, String word, int row, int column, int index) {
    if (index == word.length())
      return true;

    if (row < 0 || column < 0 || row >= ROWS || column >= COLUMNS ||
        board[row][column] != word.charAt(index) || board[row][column] == '#') {
      return false;
    }

    board[row][column] = '#';
    boolean result = helper(board, word, row + 1, column, index + 1) ||
        helper(board, word, row - 1, column, index + 1) ||
        helper(board, word, row, column + 1, index + 1) ||
        helper(board, word, row, column - 1, index + 1);

    board[row][column] = word.charAt(index);
    return result;

  }

}