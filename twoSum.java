import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;

class twoSum {

  public static void main(String[] args) {
    int[] nums = { 1, 2, 3, 4, 5 };
    int target = 9;
    twoSum ts = new twoSum();
    int[] result = ts.twoSum(nums, target);
    System.out.println("Indices: " + result[0] + ", " + result[1]);
    System.out.println("Values: " + nums[result[0]] + ", " + nums[result[1]]);
  }

  // ----------------- Brute Force Method

  // public int[] twoSum(int[] nums, int target) {
  // int[] result = new int[2];
  // for (int i = 0; i < nums.length; i++) {
  // for (int j = i+1; j < nums.length; j++) {
  // if (nums[i] + nums[j] == target) {
  // result[0] = i;
  // result[1] = j;
  // }
  // }
  // }
  // return result;
  // }

  // ----------------- HashMap Method

  public int[] twoSum(int[] nums, int target) {
    int[] result = new int[2];
    HashMap<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      int complement = target - nums[i];
      if (map.containsKey(complement)) {
        result[0] = i;
        result[1] = map.get(complement);
      }
      map.put(nums[i], i);
    }
    return result;
  }

}

// ----------------- Two-Pointer Method

// public int[] twoSum(int[] nums, int target) {
// int[][] result = new int[nums.length][2];
// for (int i = 0; i < nums.length; i++) {
// result[i][0] = nums[i]; // storing values
// result[i][1] = i; // storing their indexes
// }

// Arrays.sort(result, Comparator.comparingInt(a -> a[0])); // sorting the array

// int left = 0;
// int right = nums.length - 1;

// while (left < right) {
// int sum = result[left][0] + result[right][0];
// if (sum == target) {
// return new int[] { result[left][1], result[right][1] };
// } else if (sum < target) {
// left++;
// } else {
// right--;
// }
// }
// return new int[] { result[left][1], result[right][1] };
// }