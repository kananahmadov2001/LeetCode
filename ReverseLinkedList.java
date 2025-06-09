class ListNode {
  int val;
  ListNode next;

  ListNode() {
  } // default constructor

  ListNode(int val) {
    this.val = val;
  } // constructor with value

  ListNode(int val, ListNode next) { // constructor with value and next node
    this.val = val;
    this.next = next;
  }
}

public class ReverseLinkedList {
  public ListNode reverseList(ListNode head) {
    ListNode prev = null;
    ListNode curr = head;

    while (curr != null) {
      ListNode tmp = curr.next;
      curr.next = prev;
      prev = curr;
      curr = tmp;
    }
    return prev;
  }

  // Helper method to print the list (for testing)
  public static void printList(ListNode head) {
    while (head != null) {
      System.out.print(head.val + " -> ");
      head = head.next;
    }
    System.out.println("null");
  }

  public static void main(String[] args) {
    ListNode n4 = new ListNode(4);
    ListNode n3 = new ListNode(3, n4);
    ListNode n2 = new ListNode(2, n3);
    ListNode n1 = new ListNode(1, n2);

    System.out.println("Original List:");
    printList(n1);

    ReverseLinkedList sol = new ReverseLinkedList();
    ListNode reversedHead = sol.reverseList(n1);

    System.out.println("Reversed List:");
    printList(reversedHead);
  }
}
