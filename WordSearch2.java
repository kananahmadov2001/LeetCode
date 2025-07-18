import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WordSearch2 {
  class TrieNode {

    Map<Character, TrieNode> children;
    boolean isWord;

    public TrieNode() {
      children = new HashMap<>();
      isWord = false;
    }

    public void addWord(String word) {
      TrieNode cur = this;
      for (char c : word.toCharArray()) {
        cur.children.putIfAbsent(c, new TrieNode());
        cur = cur.children.get(c);
      }
      cur.isWord = true;
    }
  }

  class Solution {
    private Set<String> result;
    private boolean[][] visit;

    public List<String> findWords(char[][] board, String[] words) {
      result = new HashSet<>();
      visit = new boolean[board.length][board[0].length];
      TrieNode root = new TrieNode();

      for (String word : words) {
        root.addWord(word);
      }

      for (int r = 0; r < board.length; r++) {
        for (int c = 0; c < board[0].length; c++) {
          dfs(board, r, c, root, "");
        }
      }

      return new ArrayList<>(result);
    }

    private void dfs(char[][] board, int r, int c, TrieNode node, String word) {
      int ROWS = board.length;
      int COLS = board[0].length;

      // base cases: out of bounds, already visited, or no valid child in Trie
      if (r < 0 || c < 0 || r >= ROWS || c >= COLS || visit[r][c] || !node.children.containsKey(board[r][c]))
        return;

      visit[r][c] = true; // mark as visited
      node = node.children.get(board[r][c]);
      word += board[r][c];

      if (node.isWord)
        result.add(word);

      dfs(board, r + 1, c, node, word); // down
      dfs(board, r - 1, c, node, word); // up
      dfs(board, r, c + 1, node, word); // right
      dfs(board, r, c - 1, node, word); // left

      visit[r][c] = false; // unmark

    }

  }
}
