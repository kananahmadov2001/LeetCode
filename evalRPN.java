import java.util.Stack;

public class evalRPN {
  public static void main(String[] args) {
    String[] tokens = { "2", "1", "+", "3", "*" };
    evalRPN rpn = new evalRPN();
    int result = rpn.evalRPN(tokens);
    System.out.println(result);
  }

  public int evalRPN(String[] tokens) {
    Stack<Integer> stack = new Stack<>();
    for (String token : tokens) {
      if (!token.equals("+") && !token.equals("-") && !token.equals("*") && !token.equals("/")) {
        // converting a String into an actual int
        int num = Integer.parseInt(token);
        // if wanna convert int into string:
        // String str = Integer.toString(num);
        stack.push(num);
      } else {
        int b = stack.pop();
        int a = stack.pop();
        switch (token) {
          case "+":
            stack.push(a + b);
            break;
          case "-":
            stack.push(a - b);
            break;
          case "*":
            stack.push(a * b);
            break;
          case "/":
            stack.push(a / b);
            break;
        }
      }
    }
    return stack.pop();
  }
}
