import java.util.ArrayList;
import java.util.List;

public class SerDeserTree {
  // Encodes a tree to a single string.
  public String serialize(TreeNode root) {
    List<String> result = new ArrayList<>();
    dfsSerialize(root, result);
    return String.join(",", result);
  }

  private void dfsSerialize(TreeNode node, List<String> result) {
    if (node == null) {
      result.add("N");
      return;
    }
    result.add(String.valueOf(node.val));
    dfsSerialize(node.left, result);
    dfsSerialize(node.right, result);
  }

  // Decodes your encoded data to tree.
  private int index; // <-- To keep track during deserialization

  public TreeNode deserialize(String data) {
    String[] values = data.split(",");
    index = 0;
    return dfsDeserialize(values);
  }

  private TreeNode dfsDeserialize(String[] values) {
    if (values[index].equals("N")) {
      index++;
      return null;
    }
    TreeNode node = new TreeNode(Integer.parseInt(values[index]));
    index++;
    node.left = dfsDeserialize(values);
    node.right = dfsDeserialize(values);
    return node;
  }
}
