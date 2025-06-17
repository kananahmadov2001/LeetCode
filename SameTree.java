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

class SameTree {
  public boolean isSameTree(TreeNode p, TreeNode q) {
    if (p == null && q == null)
      return true;

    if (p != null && q != null && p.val == q.val) {
      return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    } else {
      return false;
    }
  }

  public static void main(String[] args) {
    TreeNode t1_left = new TreeNode(2);
    TreeNode t1_right = new TreeNode(3);
    TreeNode t1_root = new TreeNode(1, t1_left, t1_right);

    TreeNode t2_left = new TreeNode(2);
    TreeNode t2_right = new TreeNode(3);
    TreeNode t2_root = new TreeNode(1, t2_left, t2_right);

    SameTree sol = new SameTree();
    boolean result = sol.isSameTree(t1_root, t2_root);

    System.out.println("Are the two trees the same? " + result);
  }
}
