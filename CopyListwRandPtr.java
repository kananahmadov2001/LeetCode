import java.util.HashMap;
import java.util.Map;

class Node {
  int val;
  Node next;
  Node random;

  public Node(int val) {
    this.val = val;
    this.next = null;
    this.random = null;
  }
}

public class CopyListwRandPtr {

  public Node copyRandomList(Node head) {
    Map<Node, Node> map = new HashMap<>();
    map.put(null, null);

    Node current = head;
    while (current != null) {
      Node copy = new Node(current.val);
      map.put(current, copy);
      current = current.next;
    }

    current = head;
    while (current != null) {
      Node copy = map.get(current);
      copy.next = map.get(current.next);
      copy.random = map.get(current.random);
      current = current.next;
    }

    return map.get(head);
  }

  // Helper method to print the list
  public static void printList(Node head) {
    Node current = head;
    while (current != null) {
      String randomVal = current.random != null ? String.valueOf(current.random.val) : "null";
      System.out.println("Node val: " + current.val + ", Random points to: " + randomVal);
      current = current.next;
    }
  }

  public static void main(String[] args) {
    Node n1 = new Node(7);
    Node n2 = new Node(13);
    Node n3 = new Node(11);
    Node n4 = new Node(10);
    Node n5 = new Node(1);

    n1.next = n2;
    n2.next = n3;
    n3.next = n4;
    n4.next = n5;

    n2.random = n1;
    n3.random = n5;
    n4.random = n3;
    n5.random = n1;

    System.out.println("Original list:");
    printList(n1);

    CopyListwRandPtr cloner = new CopyListwRandPtr();
    Node copiedHead = cloner.copyRandomList(n1);

    System.out.println("\nCloned list:");
    printList(copiedHead);
  }
}
