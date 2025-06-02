import java.util.Arrays;
import java.util.Stack;

public class carFleet {
  public static void main(String[] args) {
    int[] position = { 10, 8, 0, 5, 3 };
    int[] speed = { 2, 4, 1, 1, 3 };
    int target = 12;
    carFleet cf = new carFleet();
    int result = cf.carFleet(target, position, speed);
    System.out.println(result);
  }

  public int carFleet(int target, int[] position, int[] speed) {
    int[][] pairs = new int[position.length][2];
    for (int i = 0; i < position.length; i++) {
      pairs[i][0] = position[i];
      pairs[i][1] = speed[i];
    }

    Arrays.sort(pairs, (a, b) -> Integer.compare(b[0], a[0]));
    Stack<Double> stack = new Stack<>();
    for (int[] pair : pairs) {
      stack.push((double) (target - pair[0]) / pair[1]);
      if (stack.size() >= 2 && stack.peek() <= stack.get(stack.size() - 2)) {
        stack.pop();
      }
    }
    return stack.size();
  }

}
