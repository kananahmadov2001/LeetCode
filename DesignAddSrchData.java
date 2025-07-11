import java.util.HashMap;

class DesignAddSrchData {

  public TrieNode root;

  public DesignAddSrchData() {
    root = new TrieNode();
  }

  public void addWord(String word) {
    TrieNode current = root;
    for (char c : word.toCharArray()) {
      current.children.putIfAbsent(c, new TrieNode());
      current = current.children.get(c);
    }
    current.endOfWord = true;
  }

  public boolean search(String word) {
    return searchHelper(word, 0, root);
  }

  private boolean searchHelper(String word, int index, TrieNode node) {
    if (index == word.length()) {
      return node.endOfWord;
    }

    char c = word.charAt(index);

    if (c == '.') {
      for (char child : node.children.keySet()) {
        if (searchHelper(word, index + 1, node.children.get(child))) {
          return true;
        }
      }
      return false;
    } else {
      if (!node.children.containsKey(c))
        return false;
      return searchHelper(word, index + 1, node.children.get(c));
    }
  }
}

class TrieNode {
  HashMap<Character, TrieNode> children = new HashMap<>();
  boolean endOfWord = false;
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */