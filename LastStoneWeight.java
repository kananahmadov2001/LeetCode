import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class LastStoneWeight {
  public static void main(String[] args) {
    int[] stones = { 2, 7, 4, 1, 8, 1, 18, 24, 33 };
    LastStoneWeight solution = new LastStoneWeight();
    int result = solution.lastStoneWeight(stones);
    System.out.println(result);
  }

  // Heap Approach
  public int lastStoneWeight(int[] stones) {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    for (int stone : stones) {
      maxHeap.offer(stone);
    }
    while (maxHeap.size() > 1) {
      int heaviest = maxHeap.poll();
      int secondHeaviest = maxHeap.poll();
      if (heaviest != secondHeaviest) {
        maxHeap.offer(heaviest - secondHeaviest);
      }
    }

    if (maxHeap.isEmpty())
      return 0;
    return maxHeap.poll();
  }

  // Sorting approach
  // public int lastStoneWeight(int[] stones) {
  // List<Integer> list = new ArrayList<>();
  // for (int stone : stones) {
  // list.add(stone);
  // }
  // Collections.sort(list);
  // while (list.size() > 1) {
  // int stone1 = list.remove(list.size() - 1);
  // int stone2 = list.remove(list.size() - 1);

  // if (stone1 != stone2) {
  // list.add(stone1 - stone2);
  // Collections.sort(list);
  // }
  // }
  // return list.size() == 0 ? 0 : list.get(0);
  // }
}
