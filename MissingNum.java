import java.util.Arrays;

public class MissingNum {
  public int missingNumber(int[] nums) {

    Arrays.sort(nums);
    for (int i = 0; i < nums.length; i++) {
      if (nums[i] != i) {
        return i;
      }
    }
    return nums.length;

    // another approach:
    // int expectedSum = nums.length * (nums.length + 1) / 2;
    // int actualSum = 0;
    // for (int num : nums) actualSum += num;
    // return expectedSum - actualSum;
  }
}
