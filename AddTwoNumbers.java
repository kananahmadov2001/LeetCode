class ListNode {
  int val;
  ListNode next;

  ListNode() {
  }

  ListNode(int val) {
    this.val = val;
  }

  ListNode(int val, ListNode next) {
    this.val = val;
    this.next = next;
  }
}

public class AddTwoNumbers {

  public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode result = new ListNode(0);
    ListNode current = result;

    int carry = 0;
    int val1 = 0;
    int val2 = 0;
    while (l1 != null || l2 != null || carry != 0) {

      if (l1 != null)
        val1 = l1.val;
      else
        val1 = 0;

      if (l2 != null)
        val2 = l2.val;
      else
        val2 = 0;

      int sum = val1 + val2 + carry;
      carry = sum / 10;
      current.next = new ListNode(sum % 10);
      current = current.next;

      if (l1 != null)
        l1 = l1.next;
      if (l2 != null)
        l2 = l2.next;
    }
    return result.next;
  }

  // Helper method to create a linked list from an array
  public static ListNode createList(int[] nums) {
    ListNode dummy = new ListNode(0);
    ListNode current = dummy;
    for (int num : nums) {
      current.next = new ListNode(num);
      current = current.next;
    }
    return dummy.next;
  }

  // Helper method to print the linked list
  public static void printList(ListNode head) {
    while (head != null) {
      System.out.print(head.val);
      if (head.next != null) {
        System.out.print(" -> ");
      }
      head = head.next;
    }
    System.out.println();
  }

  // Main method to test everything
  public static void main(String[] args) {
    AddTwoNumbers solution = new AddTwoNumbers();

    int[] l1Arr = { 2, 4, 3 };
    int[] l2Arr = { 5, 6, 4 };

    ListNode l1 = createList(l1Arr);
    ListNode l2 = createList(l2Arr);

    System.out.println("Input List 1:");
    printList(l1);
    System.out.println("Input List 2:");
    printList(l2);

    ListNode result = solution.addTwoNumbers(l1, l2);
    System.out.println("Resulting List:");
    printList(result);
  }
}
