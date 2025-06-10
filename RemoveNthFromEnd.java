import java.util.ArrayList;
import java.util.List;

// Definition for singly-linked list.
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

public class RemoveNthFromEnd {
  public ListNode removeNthFromEnd(ListNode head, int n) {
    List<ListNode> nodes = new ArrayList<>();
    ListNode current = head;
    while (current != null) {
      nodes.add(current);
      current = current.next;
    }
    if (nodes.size() == 0)
      return null;
    int removeIndex = nodes.size() - n;
    if (removeIndex == 0)
      return head.next;
    nodes.get(removeIndex - 1).next = nodes.get(removeIndex).next;
    return head;
  }

  // Helper function to create a linked list from an array
  public static ListNode createList(int[] arr) {
    ListNode dummy = new ListNode(0);
    ListNode cur = dummy;
    for (int num : arr) {
      cur.next = new ListNode(num);
      cur = cur.next;
    }
    return dummy.next;
  }

  // Helper function to print the linked list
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

  public static void main(String[] args) {
    RemoveNthFromEnd solution = new RemoveNthFromEnd();
    int[] values = { 1, 2, 3, 4, 5 };
    ListNode head = createList(values);

    System.out.println("Original list:");
    printList(head);

    int n = 2;
    head = solution.removeNthFromEnd(head, n);

    System.out.println("List after removing " + n + "-th node from the end:");
    printList(head);
  }
}
