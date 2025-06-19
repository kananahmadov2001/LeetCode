class ListNode {
  int val;
  ListNode next;

  ListNode(int val) {
    this.val = val;
  }

  ListNode(int val, ListNode next) {
    this.val = val;
    this.next = next;
  }
}

class ReverseNodesInKGroup {

  public ListNode reverseKGroup(ListNode head, int k) {
    ListNode node = head;
    int count = 0;
    while (node != null && count < k) {
      node = node.next;
      count++;
    }
    if (count < k)
      return head;

    ListNode prev = null;
    ListNode current = head;
    for (int i = 0; i < k; i++) {
      ListNode temp = current.next;
      current.next = prev;
      prev = current;
      current = temp;
    }

    head.next = reverseKGroup(current, k);
    return prev;

  }

  public void printList(ListNode head) {
    while (head != null) {
      System.out.print(head.val + (head.next != null ? " -> " : ""));
      head = head.next;
    }
    System.out.println();
  }

  public static void main(String[] args) {
    // Create sample linked list: 1 -> 2 -> 3 -> 4 -> 5
    ListNode head = new ListNode(1,
        new ListNode(2,
            new ListNode(3,
                new ListNode(4,
                    new ListNode(5)))));

    ReverseNodesInKGroup sol = new ReverseNodesInKGroup();

    System.out.print("Original List: ");
    sol.printList(head);

    ListNode reversed = sol.reverseKGroup(head, 2);

    System.out.print("Reversed List: ");
    sol.printList(reversed);
  }
}
