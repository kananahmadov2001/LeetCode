import java.util.*;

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

class LevelOrderTravers {
  public List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    Queue<TreeNode> queue = new LinkedList<>();
    queue.add(root);

    while (!queue.isEmpty()) {
      List<Integer> level = new ArrayList<>();
      for (int i = queue.size(); i > 0; i--) {
        TreeNode node = queue.poll();
        if (node != null) {
          level.add(node.val);
          queue.add(node.left);
          queue.add(node.right);
        }
      }
      if (!level.isEmpty()) {
        result.add(level);
      }
    }
    return result;
  }

  public static void main(String[] args) {
    TreeNode node4 = new TreeNode(4);
    TreeNode node5 = new TreeNode(5);
    TreeNode node6 = new TreeNode(6);
    TreeNode node2 = new TreeNode(2, node4, null);
    TreeNode node3 = new TreeNode(3, node5, node6);
    TreeNode root = new TreeNode(1, node2, node3);

    LevelOrderTravers sol = new LevelOrderTravers();
    List<List<Integer>> result = sol.levelOrder(root);

    System.out.println("Level-order traversal:");
    for (List<Integer> level : result) {
      System.out.println(level);
    }
  }
}
