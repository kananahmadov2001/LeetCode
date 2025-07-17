public class ReverseBits {
  public int reverseBits(int n) {
    int[] bits = new int[32];

    // step 1: int to int[] bits array
    for (int i = 0; i < 32; i++) {
      bits[i] = (n >>> i) & 1;
    }
    // step 2: reversing
    int left = 0;
    int right = 31;
    while (left < right) {
      int temp = bits[left];
      bits[left] = bits[right];
      bits[right] = temp;
      left++;
      right--;
    }
    // step 3: back to int
    int result = 0;
    for (int i = 0; i < 32; i++) {
      result |= (bits[i] << i);
    }
    return result;

  }
}
