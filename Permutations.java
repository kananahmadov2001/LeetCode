import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations {
  public List<List<Integer>> permute(int[] nums) {
    if (nums.length == 0)
      return Arrays.asList(new ArrayList<>());

    List<List<Integer>> result = new ArrayList<>();
    List<List<Integer>> permutations = permute(Arrays.copyOfRange(nums, 1, nums.length));
    for (List<Integer> p : permutations) {
      for (int i = 0; i <= p.size(); i++) {
        List<Integer> p_copy = new ArrayList<>(p);
        p_copy.add(i, nums[0]);
        result.add(p_copy);
      }
    }
    return result;
  }
}
