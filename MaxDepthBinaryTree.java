import java.util.LinkedList;
import java.util.Queue;

// TreeNode class definition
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

class MaxDepthBinaryTree {

  // DFS Solution (Recursive approach)
  public int maxDepth(TreeNode root) {
    if (root == null)
      return 0;

    return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
  }

  // BFS Solution
  // public int maxDepth(TreeNode root) {
  // Queue<TreeNode> queue = new LinkedList<>();

  // if (root != null)
  // queue.add(root);

  // int level = 0;

  // while (!queue.isEmpty()) {
  // int size = queue.size();
  // for (int i = 0; i < size; i++) {
  // TreeNode node = queue.poll();
  // if (node.left != null)
  // queue.add(node.left);
  // if (node.right != null)
  // queue.add(node.right);
  // }
  // level++;
  // }
  // return level;
  // }

  public static void main(String[] args) {
    TreeNode n15 = new TreeNode(15);
    TreeNode n7 = new TreeNode(7);
    TreeNode n20 = new TreeNode(20, n15, n7);
    TreeNode n9 = new TreeNode(9);
    TreeNode root = new TreeNode(3, n9, n20);

    MaxDepthBinaryTree sol = new MaxDepthBinaryTree();
    int depth = sol.maxDepth(root);

    System.out.println("Max Depth: " + depth);
  }
}
