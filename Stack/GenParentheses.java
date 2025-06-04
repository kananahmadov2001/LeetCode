import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class GenParentheses {

  public static void main(String[] args) {
    int n = 3;
    GenParentheses gp = new GenParentheses();
    List<String> result = gp.generateParenthesis(n);
    System.out.println(result);
  }

  public List<String> generateParenthesis(int n) {
    Stack<String> stack = new Stack<>();
    List<String> result = new ArrayList<>();
    backtract(0, 0, n, stack, result);
    return result;
  }

  private void backtract(int openN, int closedN, int n, Stack<String> stack, List<String> result) {
    if (openN == closedN && openN == n) {
      StringBuilder sb = new StringBuilder();
      for (String s : stack) {
        sb.append(s);
      }
      result.add(sb.toString());
      return;
    }

    if (openN < n) {
      stack.push("(");
      backtract(openN + 1, closedN, n, stack, result);
      stack.pop();
    }

    if (closedN < openN) {
      stack.push(")");
      backtract(openN, closedN + 1, n, stack, result);
      stack.pop();
    }
  }
}
