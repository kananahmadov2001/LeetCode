import java.util.*;

// Definition for a binary tree node
class TreeNode {
  int val;
  TreeNode left;
  TreeNode right;

  TreeNode(int val) {
    this.val = val;
  }

  TreeNode(int val, TreeNode left, TreeNode right) {
    this.val = val;
    this.left = left;
    this.right = right;
  }
}

class DiameterOfBinaryTree {

  // Brute Force Solution
  public int diameterOfBinaryTree(TreeNode root) {
    if (root == null)
      return 0;
    int leftHeight = maxHeight(root.left);
    int rightHeight = maxHeight(root.right);
    int diameter = leftHeight + rightHeight;
    int notThroughRoot = Math.max(diameterOfBinaryTree(root.left), diameterOfBinaryTree(root.right));
    return Math.max(diameter, notThroughRoot);
  }

  public int maxHeight(TreeNode root) {
    if (root == null)
      return 0;
    return 1 + Math.max(maxHeight(root.left), maxHeight(root.right));
  }

  // DFS Recursive solution
  // private int res = 0;
  // public int diameterOfBinaryTree(TreeNode root) {
  // dfs(root);
  // return res;
  // }

  // private int dfs(TreeNode node) {
  // if (node == null)
  // return 0;

  // int left = dfs(node.left);
  // int right = dfs(node.right);
  // res = Math.max(res, left + right);
  // return 1 + Math.max(left, right);
  // }

  public static void main(String[] args) {
    TreeNode n4 = new TreeNode(4);
    TreeNode n5 = new TreeNode(5);
    TreeNode n2 = new TreeNode(2, n4, n5);
    TreeNode n3 = new TreeNode(3);
    TreeNode root = new TreeNode(1, n2, n3);

    DiameterOfBinaryTree sol = new DiameterOfBinaryTree();
    int diameter = sol.diameterOfBinaryTree(root);

    System.out.println("Diameter of the Binary Tree: " + diameter);
  }
}
