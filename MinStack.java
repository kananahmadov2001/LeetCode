import java.util.Stack;

public class MinStack {

  public static void main(String[] args) {
    MinStack ms = new MinStack();
    ms.push(2);
    ms.push(3);
    ms.push(4);
    ms.push(5);
    ms.push(1);
    ms.push(0);
    System.out.println(stack);
    System.out.println(minStack);
    System.out.println(ms.getMin());
    ms.pop();
    System.out.println(stack);
    System.out.println(minStack);
    System.out.println(ms.getMin());
  }

  // main idea is using two stacks: one for values, one for current min
  private static Stack<Integer> stack;
  private static Stack<Integer> minStack;

  public MinStack() {
    stack = new Stack<>();
    minStack = new Stack<>();
  }

  public void push(int val) {
    stack.push(val);
    if (minStack.isEmpty() || val <= minStack.peek()) {
      minStack.push(val);
    }
  }

  public void pop() {
    if (stack.isEmpty())
      return;
    int top = stack.pop();
    if (top == minStack.peek()) {
      minStack.pop();
    }
  }

  public int top() {
    return stack.peek();
  }

  public int getMin() {
    return minStack.peek();
  }
}
