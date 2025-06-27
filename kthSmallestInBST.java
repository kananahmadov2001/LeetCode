import java.util.ArrayList;
import java.util.List;

public class kthSmallestInBST {
  public int kthSmallest(TreeNode root, int k) {
    List<Integer> list = new ArrayList<>();
    dfs(root, list);
    return list.get(k - 1);
  }

  public void dfs(TreeNode node, List<Integer> list) {
    if (node == null)
      return;
    dfs(node.left, list);
    list.add(node.val);
    dfs(node.right, list);
  }
}
