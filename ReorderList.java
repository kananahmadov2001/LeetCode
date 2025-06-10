import java.util.ArrayList;
import java.util.List;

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

public class ReorderList {
  public void reorderList(ListNode head) {
    if (head == null) {
      return;
    }

    List<ListNode> nodes = new ArrayList<>();
    ListNode cur = head;
    while (cur != null) {
      nodes.add(cur);
      cur = cur.next;
    }

    int i = 0;
    int j = nodes.size() - 1;
    while (i < j) {
      nodes.get(i).next = nodes.get(j);
      i++;
      nodes.get(j).next = nodes.get(i);
      j--;
    }

    nodes.get(i).next = null;
  }

  ////////////////////////////////////////////////////////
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

  // Main function to test it
  public static void main(String[] args) {
    ReorderList solution = new ReorderList();
    int[] values = { 1, 2, 3, 4, 5 };
    ListNode head = createList(values);

    System.out.println("Original list:");
    printList(head);

    solution.reorderList(head);

    System.out.println("Reordered list:");
    printList(head);
  }
}
