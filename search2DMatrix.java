public class search2DMatrix {
  public static void main(String[] args) {
    int[][] matrix = { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };
    int target = 11;
    search2DMatrix sm = new search2DMatrix();
    boolean result = sm.searchMatrix(matrix, target);
    System.out.println(result);
  }

  public boolean searchMatrix(int[][] matrix, int target) {
    int matrix_row = matrix.length;
    int matrix_column = matrix[0].length;
    int top = 0;
    int bottom = matrix_row - 1;
    int row = -1;

    while (top <= bottom) {
      int mid = top + (bottom - top) / 2;
      if (target > matrix[mid][matrix_column - 1]) {
        top = mid + 1;
      } else if (target < matrix[mid][0]) {
        bottom = mid - 1;
      } else {
        row = mid;
        break;
      }
    }

    if (row == -1)
      return false;

    int left = 0;
    int right = matrix_column - 1;
    while (left <= right) {
      int middle = left + (right - left) / 2;
      if (target < matrix[row][middle]) {
        right = middle - 1;
      } else if (target > matrix[row][middle]) {
        left = middle + 1;
      } else {
        return true;
      }
    }
    return false;
  }

}
