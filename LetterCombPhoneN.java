import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LetterCombPhoneN {
  private static Map<Character, String> digitToChar = new HashMap<>();
  static {
    digitToChar.put('2', "abc");
    digitToChar.put('3', "def");
    digitToChar.put('4', "ghi");
    digitToChar.put('5', "jkl");
    digitToChar.put('6', "mno");
    digitToChar.put('7', "pqrs");
    digitToChar.put('8', "tuv");
    digitToChar.put('9', "wxyz");
  }
  private String digits;
  private List<String> result;

  public List<String> letterCombinations(String digits) {
    this.digits = digits;
    result = new ArrayList<>();
    if (digits == null || digits.isEmpty())
      return result;
    backtrack(0, "");
    return result;
  }

  private void backtrack(int index, String path) {
    if (index == digits.length()) {
      result.add(path);
      return;
    }
    String letters = digitToChar.get(digits.charAt(index));
    for (char c : letters.toCharArray()) {
      backtrack(index + 1, path + c);
    }
  }
}
