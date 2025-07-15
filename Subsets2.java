import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Subsets2 {
  public List<List<Integer>> result;

  public List<List<Integer>> subsetsWithDup(int[] nums) {
    result = new ArrayList<>();
    Arrays.sort(nums);
    backtrack(nums, 0, new ArrayList<>());
    return result;
  }

  public void backtrack(int[] nums, int start, List<Integer> current) {

    result.add(new ArrayList(current));
    if (nums.length == 0)
      return;
    for (int i = start; i < nums.length; i++) {
      if (i > start && nums[i] == nums[i - 1])
        continue;
      current.add(nums[i]);
      backtrack(nums, i + 1, current);
      current.remove(current.size() - 1);
    }
  }
}
