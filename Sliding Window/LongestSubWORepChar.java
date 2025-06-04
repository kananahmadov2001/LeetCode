import java.util.HashSet;

public class LongestSubWORepChar {

  public static void main(String[] args) {
    String s = "kanan";
    LongestSubWORepChar lsb = new LongestSubWORepChar();
    int result = lsb.lengthOfLongestSubstring(s);
    System.out.println(result);
  }

  public int lengthOfLongestSubstring(String s) {
    HashSet<Character> set = new HashSet<>();
    char[] charS = s.toCharArray();
    int left = 0;
    int result = 0;

    for (int right = 0; right < charS.length; right++) {
      while (set.contains(charS[right])) {
        set.remove(charS[left]);
        left++;
      }
      set.add(charS[right]);
      result = Math.max(result, right - left + 1);
    }
    return result;
  }
}
