public class FibonacciSeries {
  public static void main(String[] args) {
    int index = 7;
    FibonacciSeries solution = new FibonacciSeries();
    int result = solution.fibonacci(index);
    System.out.println(result);
  }

  public int fibonacci(int index) {
    if (index == 0)
      return 0;
    if (index == 1)
      return 1;

    int num1 = 1;
    int num2 = 1;
    int sum = 0;
    for (int i = 2; i < index; i++) {
      sum = num1 + num2;
      num1 = num2;
      num2 = sum;
    }
    return num2;
  }

}
