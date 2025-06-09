import java.util.HashSet;

// Definition for singly-linked list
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

public class LinkedListCycle {
  public boolean hasCycle(ListNode head) {
    HashSet<ListNode> set = new HashSet<>();
    ListNode current = head;

    while (current != null) {
      if (set.contains(current)) {
        return true;
      }
      set.add(current);
      current = current.next;
    }
    return false;
  }

  // Helper method to print the list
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
    // create a cycle (node 4 points back to node 2)
    n4.next = n2;
    System.out.println("Testing cycle detection:");
    // printList(n1);
    LinkedListCycle sol = new LinkedListCycle();
    boolean result = sol.hasCycle(n1);
    System.out.println(result);

    ListNode m3 = new ListNode(3);
    ListNode m2 = new ListNode(2, m3);
    ListNode m1 = new ListNode(1, m2);
    System.out.println("\nTesting no cycle list:");
    printList(m1);
    boolean result2 = sol.hasCycle(m1);
    System.out.println(result2);
  }
}
