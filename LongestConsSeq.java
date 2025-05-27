import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class LongestConsSeq {

  public static void main(String[] args) {
    int[] nums = { 0, 0, 1, 2, 3, 4, 5, 6, 7, 8 };
    LongestConsSeq LCS = new LongestConsSeq();
    int result = LCS.longestConsecutive(nums);
    System.out.println("Answer is " + result);
  }

  public int longestConsecutive(int[] nums) {
    Arrays.sort(nums);
    System.out.println(Arrays.toString(nums));

    if (nums.length == 0)
      return 0;

    int current = 1;
    int longest = 1;

    for (int i = 1; i < nums.length; i++) {
      if (nums[i] == nums[i - 1]) {
        continue;
      } else if (nums[i] - nums[i - 1] == 1) {
        current++;
      } else {
        longest = Math.max(longest, current);
        current = 1;
      }
    }

    longest = Math.max(longest, current);
    return longest;
  }

  // ------------ More Optimized Approach (using HashMap)

  // Key: a number
  // Value: the length of the consecutive sequence it belongs to

  // public int longestConsecutive(int[] nums) {
  // Map<Integer, Integer> map = new HashMap<>();
  // int longest = 0;

  // for (int num : nums) {
  // if (!map.containsKey(num)) {
  // int left = map.getOrDefault(num - 1, 0); // left sequence
  // int right = map.getOrDefault(num + 1, 0); // right sequence
  // int cL = left + right + 1; // new length

  // map.put(num, cL); // put to the map
  // map.put(num - left, cL); // update
  // map.put(num + right, cL); // update

  // longest = Math.max(longest, cL);
  // }
  // }
  // return longest;
  // }

}
