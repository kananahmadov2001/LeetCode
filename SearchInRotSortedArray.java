public class SearchInRotSortedArray {

  public static void main(String[] args) {
    int[] nums = { 2, 3, 4, 5, 6, 7, 8, 9, 0, 1 };
    int target = 0;
    SearchInRotSortedArray sirsa = new SearchInRotSortedArray();
    int result = sirsa.search(nums, target);
    System.out.println(result);
  }

  public int search(int[] nums, int target) {
    int left = 0;
    int right = nums.length - 1;

    while (left <= right) {
      int m = left + (right - left) / 2;
      if (nums[left] == target)
        return left;
      if (nums[right] == target)
        return right;
      if (nums[m] == target)
        return m;

      // sorted left half
      if (nums[m] >= nums[left]) {
        if (target >= nums[left] && target <= nums[m])
          right = m - 1;
        else
          left = m + 1;
      }

      // sorted right half
      if (nums[m] <= nums[right]) {
        if (target <= nums[right] && target >= nums[m])
          left = m + 1;
        else
          right = m - 1;
      }

    }
    return -1;
  }
}
