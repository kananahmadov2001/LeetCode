import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum2 {
  private List<List<Integer>> res;

  public List<List<Integer>> combinationSum2(int[] candidates, int target) {
    res = new ArrayList<>();
    Arrays.sort(candidates);
    backtrack(candidates, target, 0, new ArrayList<>());
    return res;
  }

  private void backtrack(int[] candidates, int target, int start, List<Integer> current) {
    if (target == 0) {
      res.add(new ArrayList<>(current));
      return;
    }

    for (int i = start; i < candidates.length; i++) {

      if (i > start && candidates[i] == candidates[i - 1])
        continue;
      if (candidates[i] > target)
        break;

      current.add(candidates[i]);
      backtrack(candidates, target - candidates[i], i + 1, current);
      current.remove(current.size() - 1);
    }
  }
}
