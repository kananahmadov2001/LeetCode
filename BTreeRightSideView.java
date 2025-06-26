import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BTreeRightSideView {
  public List<Integer> rightSideView(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    Queue<TreeNode> queue = new LinkedList<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
      TreeNode rightSide = null;
      int queueLength = queue.size();
      for (int i = 0; i < queueLength; i++) {
        TreeNode node = queue.poll();
        if (node != null) {
          rightSide = node;
          queue.offer(node.left);
          queue.offer(node.right);
        }
      }
      if (rightSide != null) {
        result.add(rightSide.val);
      }
    }
    return result;
  }
}
