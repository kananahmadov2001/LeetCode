// Definition for a binary tree node
class TreeNode {
  int val;
  TreeNode left;
  TreeNode right;

  TreeNode() {
  }

  TreeNode(int val) {
    this.val = val;
  }

  TreeNode(int val, TreeNode left, TreeNode right) {
    this.val = val;
    this.left = left;
    this.right = right;
  }
}

class BalancedBinaryTree {
  public boolean isBalanced(TreeNode root) {
    if (root == null)
      return true;

    int left = maxHeight(root.left);
    int right = maxHeight(root.right);

    if (Math.abs(left - right) > 1)
      return false;

    return isBalanced(root.left) && isBalanced(root.right);
  }

  public int maxHeight(TreeNode root) {
    if (root == null)
      return 0;

    return 1 + Math.max(maxHeight(root.left), maxHeight(root.right));
  }

  public static void main(String[] args) {
    TreeNode leftDeep = new TreeNode(4);
    TreeNode leftMid = new TreeNode(3, leftDeep, null);
    TreeNode leftTop = new TreeNode(2, leftMid, null);

    TreeNode rightDeep = new TreeNode(4);
    TreeNode rightMid = new TreeNode(3, null, rightDeep);
    TreeNode rightTop = new TreeNode(2, null, rightMid);

    TreeNode root = new TreeNode(1, leftTop, rightTop);

    BalancedBinaryTree sol = new BalancedBinaryTree();
    boolean result = sol.isBalanced(root);

    System.out.println("Is the tree balanced? " + result);
  }
}
