import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
  private List<List<Integer>> res;

  public List<List<Integer>> combinationSum(int[] candidates, int target) {
    res = new ArrayList<>();
    List<Integer> current = new ArrayList();
    backtrack(candidates, target, current, 0);
    return res;
  }

  public void backtrack(int[] candidates, int target, List<Integer> current, int index) {

    if (target == 0) {
      res.add(new ArrayList(current));
      return;
    }
    if (target < 0 || index >= candidates.length)
      return;

    current.add(candidates[index]);
    backtrack(candidates, target - candidates[index], current, index);
    current.remove(current.size() - 1);
    backtrack(candidates, target, current, index + 1);
  }

}
