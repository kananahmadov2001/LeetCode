import java.util.Arrays;

public class ConstructBTPreInOrder {
  public TreeNode buildTree(int[] preorder, int[] inorder) {
    if (preorder.length == 0 || inorder.length == 0)
      return null;
    TreeNode root = new TreeNode(preorder[0]);
    int rootIndex = -1;
    for (int i = 0; i < inorder.length; i++) {
      if (inorder[i] == preorder[0]) {
        rootIndex = i;
        break;
      }
    }
    int[] leftPreorder = Arrays.copyOfRange(preorder, 1, rootIndex + 1);
    int[] leftInorder = Arrays.copyOfRange(inorder, 0, rootIndex);
    root.left = buildTree(leftPreorder, leftInorder);

    int[] rightPreorder = Arrays.copyOfRange(preorder, rootIndex + 1, preorder.length);
    int[] rightInorder = Arrays.copyOfRange(inorder, rootIndex + 1, inorder.length);
    root.right = buildTree(rightPreorder, rightInorder);

    return root;
  }
}