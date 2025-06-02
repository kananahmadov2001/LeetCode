import java.util.Arrays;
import java.util.Stack;

public class dailyTemperatures {

  public static void main(String[] args) {
    int[] temperatures = { 10, 20, 30, 40, 10, 50, 100 };
    dailyTemperatures dp = new dailyTemperatures();
    int[] result = dp.dailyTemperatures(temperatures);
    System.out.println(Arrays.toString(result));
  }

  // ----------------- Brute Force Method

  // public int[] dailyTemperatures(int[] temperatures) {
  // int[] result = new int[temperatures.length];
  // for (int i = 0; i < temperatures.length; i++) {
  // for (int j = i + 1; j < temperatures.length; j++) {
  // if (temperatures[j] > temperatures[i]) {
  // result[i] = j - i;
  // break;
  // } else {
  // result[i] = 0;
  // }
  // }
  // }

  // return result;
  // }

  // ----------------- Stack Method

  public int[] dailyTemperatures(int[] temperatures) {
    int[] result = new int[temperatures.length];
    Stack<Integer> stack = new Stack<>();

    for (int i = 0; i < temperatures.length; i++) {
      while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
        int index = stack.pop();
        result[index] = i - index;
      }
      stack.push(i);
    }
    return result;
  }

}
