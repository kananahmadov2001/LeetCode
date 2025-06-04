import java.util.HashMap;

public class LongestRepeatingCharRep {

  public static void main(String[] args) {
    String s = "ABAB";
    int k = 2;
    LongestRepeatingCharRep lrc = new LongestRepeatingCharRep();
    int result = lrc.characterReplacement(s, k);
    System.out.println(result);
  }

  public int characterReplacement(String s, int k) {
    HashMap<Character, Integer> map = new HashMap<>();
    int left = 0;
    int result = 0;
    int maxf = 0;

    for (int right = 0; right < s.length(); right++) {
      map.put(s.charAt(right), map.getOrDefault(s.charAt(right), 0) + 1);
      maxf = Math.max(maxf, map.get(s.charAt(right)));
      while ((right - left + 1) - maxf > k) {
        map.put(s.charAt(left), map.get(s.charAt(left)) - 1);
        left++;
      }
      result = Math.max(result, (right - left + 1));
    }
    return result;
  }
}
