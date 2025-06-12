import java.util.ArrayList;
import java.util.List;

public class MergeKSortedLists {
  public ListNode mergeKLists(ListNode[] lists) {
    if (lists.length == 0)
      return null;
    while (lists.length > 1) {
      List<ListNode> mergedLists = new ArrayList<>();
      for (int i = 0; i < lists.length; i += 2) {
        ListNode list1 = lists[i];
        ListNode list2;
        if ((i + 1) >= lists.length) {
          list2 = null;
        } else {
          list2 = lists[i + 1];
        }
        mergedLists.add(mergeList(list1, list2));
      }
      lists = mergedLists.toArray(new ListNode[0]);
    }
    return lists[0];
  }

  public ListNode mergeList(ListNode list1, ListNode list2) {
    ListNode dummy = new ListNode(0);
    ListNode node = dummy;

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
    }
    if (list2 != null) {
      node.next = list2;
    }

    return dummy.next;
  }
}
