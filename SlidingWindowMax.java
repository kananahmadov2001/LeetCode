import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class SlidingWindowMax {

  public static void main(String[] args) {
    int[] nums = { 1, 2, 3, 4, 5, 6, 90, 23, 56 };
    int k = 2;
    SlidingWindowMax swm = new SlidingWindowMax();
    int[] result = swm.maxSlidingWindow(nums, k);
    System.out.println(Arrays.toString(result));
  }

  // --------------- Brute Force Method

  // public int[] maxSlidingWindow(int[] nums, int k) {
  // int[] result = new int[nums.length - k + 1];
  // int result_index = 0;
  // for (int left = 0; left <= nums.length - k; left++) {
  // int max = Integer.MIN_VALUE;
  // for (int i = left; i < left + k; i++) {
  // max = Math.max(max, nums[i]);
  // }
  // result[result_index++] = max;
  // }
  // return result;
  // }

  // --------------- Optimal Solution - using Deque

  public int[] maxSlidingWindow(int[] nums, int k) {
    int[] result = new int[nums.length - k + 1];
    Deque<Integer> dq = new LinkedList<>();
    int left = 0;
    int right = 0;

    while (right < nums.length) {
      while (!dq.isEmpty() && nums[dq.getLast()] < nums[right]) {
        dq.removeLast();
      }
      dq.add(right);

      if (left > dq.getFirst()) {
        dq.removeFirst();
      }

      if ((right + 1) >= k) {
        result[left] = nums[dq.getFirst()];
        left++;
      }
      right++;
    }
    return result;
  }

}
