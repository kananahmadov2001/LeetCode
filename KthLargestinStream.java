import java.util.PriorityQueue;

public class KthLargestinStream {
  private PriorityQueue<Integer> minHeap;
  private int k;

  public KthLargestinStream(int k, int[] nums) {
    this.minHeap = new PriorityQueue<>();
    this.k = k;
    for (int num : nums) {
      minHeap.offer(num);
      if (minHeap.size() > k)
        minHeap.poll();
    }
  }

  public int add(int val) {
    minHeap.offer(val);
    if (minHeap.size() > k)
      minHeap.poll();

    return minHeap.peek();
  }
}
