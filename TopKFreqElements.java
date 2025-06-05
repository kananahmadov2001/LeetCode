import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFreqElements {

  public static void main(String[] args) {
    int[] nums = { 1, 1, 1, 1, 1, 4, 4, 4, 4, 4, 2, 3, 7, 8, 9, 19, 23, 34 };
    int k = 3;
    TopKFreqElements topK = new TopKFreqElements();
    int[] result = topK.topKFrequent(nums, k);
    System.out.println(Arrays.toString(result));
  }

  // ----------------- PQ with HashMap Method

  public int[] topKFrequent(int[] nums, int k) {

    HashMap<Integer, Integer> map = new HashMap<>();
    int[] result = new int[k];

    for (int num : nums) {
      map.put(num, map.getOrDefault(num, 0) + 1);
    }

    PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
      heap.offer(new int[] { entry.getValue(), entry.getKey() });
      if (heap.size() > k) {
        heap.poll();
      }
    }

    for (int i = 0; i < k; i++) {
      result[i] = heap.poll()[1];
    }
    return result;

  }

}
