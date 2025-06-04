import java.util.Stack;

public class ValidParentheses {
  public static void main(String[] args) {
    String s = "{{([])}}";
    ValidParentheses vp = new ValidParentheses();
    boolean result = vp.isValid(s);
    System.out.println(result);
  }

  public boolean isValid(String s) {
    Stack<Character> stack = new Stack<>();

    for (char c : s.toCharArray()) {
      if (c == '(' || c == '[' || c == '{') {
        stack.push(c);
      } else {
        if (stack.isEmpty())
          return false;
        char top = stack.pop(); // pop() removes and returns, peek() only returns
        if (c == ')' && top != '(' || c == '}' && top != '{' || c == ']' && top != '[') {
          return false;
        }
      }
    }
    return stack.isEmpty();
  }
}
