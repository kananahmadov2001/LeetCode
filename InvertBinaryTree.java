import java.util.LinkedList;
import java.util.Queue;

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

class InvertBinaryTree {

  // DFS Solution
  public TreeNode invertTree(TreeNode root) {
    if (root == null)
      return null;

    TreeNode temp = root.left;
    root.left = root.right;
    root.right = temp;

    invertTree(root.left);
    invertTree(root.right);
    return root;
  }

  // BFS Solution
  // public TreeNode invertTree(TreeNode root) {
  // if (root == null)
  // return null;

  // Queue<TreeNode> queue = new LinkedList<>();
  // queue.offer(root);
  // while (!queue.isEmpty()) {
  // TreeNode node = queue.poll();
  // TreeNode temp = node.left;
  // node.left = node.right;
  // node.right = temp;
  // if (node.left != null) {
  // queue.offer(node.left);
  // }
  // if (node.right != null) {
  // queue.offer(node.right);
  // }
  // }
  // return root;
  // }

  public static void main(String[] args) {
    // Build a sample binary tree: [4,2,7,1,3,6,9]
    TreeNode n1 = new TreeNode(1);
    TreeNode n3 = new TreeNode(3);
    TreeNode n6 = new TreeNode(6);
    TreeNode n9 = new TreeNode(9);
    TreeNode n2 = new TreeNode(2, n1, n3);
    TreeNode n7 = new TreeNode(7, n6, n9);
    TreeNode root = new TreeNode(4, n2, n7);

    InvertBinaryTree solution = new InvertBinaryTree();
    TreeNode inverted = solution.invertTree(root);
    printInOrder(inverted);
  }

  public static void printInOrder(TreeNode root) {
    if (root == null)
      return;
    System.out.print(root.val + " ");
    printInOrder(root.left);
    printInOrder(root.right);
  }
}
