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

class SubTreeOfAnotherTree {
  public boolean isSubtree(TreeNode root, TreeNode subRoot) {
    if (root == null)
      return false;
    if (subRoot == null)
      return true; // an empty tree is always a subtree

    if (isSameTree(root, subRoot))
      return true;

    return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
  }

  public boolean isSameTree(TreeNode root, TreeNode subRoot) {
    if (root == null && subRoot == null)
      return true;

    if (root != null && subRoot != null && root.val == subRoot.val) {
      return isSameTree(root.left, subRoot.left) && isSameTree(root.right, subRoot.right);
    } else {
      return false;
    }
  }

  public static void main(String[] args) {

    TreeNode t1_left = new TreeNode(1);
    TreeNode t1_right = new TreeNode(2);
    TreeNode t1_mid = new TreeNode(4, t1_left, t1_right);
    TreeNode t1 = new TreeNode(3, t1_mid, new TreeNode(5));

    TreeNode t2 = new TreeNode(4, new TreeNode(1), new TreeNode(2));

    SubTreeOfAnotherTree sol = new SubTreeOfAnotherTree();
    boolean result = sol.isSubtree(t1, t2);

    System.out.println("Is subRoot a subtree of root? " + result);
  }
}
