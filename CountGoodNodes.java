public class CountGoodNodes {
  public int goodNodes(TreeNode root) {
    return dfs(root, root.val);
  }

  private int dfs(TreeNode node, int maxVal) {
    if (node == null)
      return 0;
    int result = 0;
    if (node.val >= maxVal) {
      result = 1;
    } else {
      result = 0;
    }
    maxVal = Math.max(maxVal, node.val);
    result += dfs(node.left, maxVal);
    result += dfs(node.right, maxVal);
    return result;
  }
}
