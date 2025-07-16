public class CountingBits {
  public int[] countBits(int n) {
    int[] result = new int[n + 1];
    for (int i = 0; i <= n; i++) {
      int count = 0;
      int x = i;

      while (x != 0) {
        x = x & (x - 1);
        count++;
      }
      result[i] = count;
    }
    return result;
  }
}
