import java.util.ArrayList;
import java.util.List;

public class PalindromePartition {
  public List<List<String>> result;

  public List<List<String>> partition(String s) {
    result = new ArrayList<>();
    backtrack(s, 0, new ArrayList<>());
    return result;
  }

  public void backtrack(String s, int start, List<String> current) {
    if (start == s.length()) {
      result.add(new ArrayList(current));
      return;
    }
    for (int i = start; i < s.length(); i++) {
      String substr = s.substring(start, i + 1);
      if (isPalindrome(substr)) {
        current.add(substr);
        backtrack(s, i + 1, current);
        current.remove(current.size() - 1);
      }
    }
  }

  private boolean isPalindrome(String s) {
    int left = 0;
    int right = s.length() - 1;
    while (left < right) {
      if (s.charAt(left++) != s.charAt(right--))
        return false;
    }
    return true;
  }

}
