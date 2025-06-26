public class ValidBST {

  public static class TreeNode {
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

  public boolean isValidBST(TreeNode root) {
    return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE); // Use long to prevent overflow
  }

  private boolean isValid(TreeNode node, long min, long max) {
    if (node == null)
      return true;

    if (node.val <= min || node.val >= max)
      return false;

    return isValid(node.left, min, node.val) &&
        isValid(node.right, node.val, max);
  }

  public static void main(String[] args) {
    TreeNode validTree = new TreeNode(2, new TreeNode(1), new TreeNode(3));
    TreeNode invalidTree = new TreeNode(5,
        new TreeNode(1),
        new TreeNode(4,
            new TreeNode(3),
            new TreeNode(6)));

    ValidBST sol = new ValidBST();

    System.out.println("Is validTree a valid BST? " + sol.isValidBST(validTree));
    System.out.println("Is invalidTree a valid BST? " + sol.isValidBST(invalidTree));
  }
}