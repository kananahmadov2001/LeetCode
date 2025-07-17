public class SumOfTwoInts {
  public int getSum(int a, int b) {
    if (a == 0)
      return b;
    if (b == 0)
      return a; // base case, also meaning no carry
    if (a == b)
      return 2 * a;

    int sum = a ^ b; // adding without carry
    int carry = (a & b) << 1; // carry
    return getSum(sum, carry);
  }
}
