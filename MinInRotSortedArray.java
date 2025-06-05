public class MinInRotSortedArray {

  public static void main(String[] args) {
    int[] nums = { 4, 5, 6, 1, 2, 3 };
    MinInRotSortedArray mirs = new MinInRotSortedArray();
    int result = mirs.findMin(nums);
    System.out.println(result);
  }

  public int findMin(int[] nums) {
    int left = 0;
    int right = nums.length - 1;

    while (left < right) {
      int m = left + (right - left) / 2;

      if (nums[m] > nums[right])
        left = m + 1;

      else
        right = m;
    }
    return nums[left];
  }
}
