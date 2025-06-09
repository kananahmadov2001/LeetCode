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

public class MergeTwoSortedLists {

  public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    ListNode merged = new ListNode(0);
    ListNode node = merged;

    while (list1 != null && list2 != null) {
      if (list1.val < list2.val) {
        node.next = list1;
        list1 = list1.next;
      } else {
        node.next = list2;
        list2 = list2.next;
      }
      node = node.next;
    }

    if (list1 != null) {
      node.next = list1;
    } else {
      node.next = list2;
    }
    return merged.next;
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
    // Create first linked list: 1 -> 2 -> 4
    ListNode n3 = new ListNode(4);
    ListNode n2 = new ListNode(2, n3);
    ListNode n1 = new ListNode(1, n2);

    // Create second linked list: 1 -> 3 -> 5
    ListNode m3 = new ListNode(5);
    ListNode m2 = new ListNode(3, m3);
    ListNode m1 = new ListNode(1, m2);

    System.out.println("List 1:");
    printList(n1);
    System.out.println("List 2:");
    printList(m1);

    // Merge the two lists
    MergeTwoSortedLists sol = new MergeTwoSortedLists();
    ListNode mergedHead = sol.mergeTwoLists(n1, m1);

    System.out.println("Merged List:");
    printList(mergedHead);
  }

}
