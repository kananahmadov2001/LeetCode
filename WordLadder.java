import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class WordLadder {
  public int ladderLength(String beginWord, String endWord, List<String> wordList) {
    if (!wordList.contains(endWord) || beginWord.equals(endWord))
      return 0;
    Set<String> words = new HashSet<>(wordList);
    int count = 0;

    Queue<String> queue = new LinkedList<>();
    queue.offer(beginWord);

    while (!queue.isEmpty()) {
      count++;
      for (int i = queue.size(); i > 0; i--) {
        String currentWord = queue.poll();
        if (currentWord.equals(endWord))
          return count;

        for (int j = 0; j < currentWord.length(); j++) {
          for (char c = 'a'; c <= 'z'; c++) {
            if (c == currentWord.charAt(j))
              continue;
            String neighbor = currentWord.substring(0, j) + c + currentWord.substring(j + 1);
            if (words.contains(neighbor)) {
              queue.offer(neighbor);
              words.remove(neighbor);
            }
          }
        }
      }
    }
    return 0;
  }
}
