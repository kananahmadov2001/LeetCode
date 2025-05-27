import java.util.Arrays;
import java.util.HashMap;

public class twoSum_2 {
  public static void main(String[] args) {
    int[] numbers = { 1, 2, 7, 9, 13, 104 };
    int target = 105;
    twoSum_2 ts = new twoSum_2();
    int[] result = ts.twoSum(numbers, target);
    System.out.println(Arrays.toString(result));
  }

  public int[] twoSum(int[] numbers, int target) {
    int[] result = new int[2];
    HashMap<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < numbers.length; i++) {
      int complement = target - numbers[i];
      if (map.containsKey(complement)) {
        result[0] = i + 1;
        result[1] = map.get(complement) + 1;
      }
      map.put(numbers[i], i);
    }
    Arrays.sort(result);
    return result;
  }

}
