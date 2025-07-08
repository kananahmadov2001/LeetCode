import java.util.Collections;
import java.util.PriorityQueue;

public class MedianFinder {
  private PriorityQueue<Integer> minheap;
  private PriorityQueue<Integer> maxheap;

  public MedianFinder() {
    minheap = new PriorityQueue<>();
    maxheap = new PriorityQueue<>(Collections.reverseOrder());
  }

  public void addNum(int num) {
    minheap.offer(num);
    maxheap.offer(minheap.poll());
    if (minheap.size() < maxheap.size()) {
      minheap.offer(maxheap.poll());
    }
  }

  public double findMedian() {
    if (minheap.size() > maxheap.size())
      return minheap.peek();
    else if (maxheap.size() > minheap.size())
      return maxheap.peek();
    else
      return (minheap.peek() + maxheap.peek()) / 2.0;
  }
}