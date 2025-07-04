public class BTMaxPathSum {
  int result = Integer.MIN_VALUE;

  public int maxPathSum(TreeNode root) {
    dfs(root);
    return result;
  }

  private int getMax(TreeNode root) {
    if (root == null)
      return 0;
    int leftMax = getMax(root.left);
    int rightMax = getMax(root.right);
    int path = root.val + Math.max(leftMax, rightMax);
    return Math.max(0, path);
  }

  private void dfs(TreeNode root) {
    if (root == null)
      return;
    int left = getMax(root.left);
    int right = getMax(root.right);
    result = Math.max(result, root.val + left + right);
    dfs(root.left);
    dfs(root.right);
  }
}
