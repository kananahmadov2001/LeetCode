import java.util.HashMap;

public class MinWindowSubstring {

  public static void main(String[] args) {
    String s = "abcdef";
    String t = "bce";
    MinWindowSubstring mws = new MinWindowSubstring();
    String result = mws.minWindow(s, t);
    System.out.println(result);
  }

  public String minWindow(String s, String t) {
    if (t.isEmpty() || t.length() > s.length())
      return "";

    HashMap<Character, Integer> tmap = new HashMap<>();
    HashMap<Character, Integer> window = new HashMap<>();

    for (char c : t.toCharArray()) {
      tmap.put(c, tmap.getOrDefault(c, 0) + 1);
    }

    int have = 0;
    int need = tmap.size();
    int[] result = { -1, -1 };
    int resultLength = Integer.MAX_VALUE;

    int left = 0;
    for (int right = 0; right < s.length(); right++) {
      window.put(s.charAt(right), window.getOrDefault(s.charAt(right), 0) + 1);

      if (tmap.containsKey(s.charAt(right)) && window.get(s.charAt(right)).equals(tmap.get(s.charAt(right)))) {
        have++;
      }

      while (have == need) {
        if ((right - left + 1) < resultLength) {
          resultLength = right - left + 1;
          result[0] = left;
          result[1] = right;
        }
        window.put(s.charAt(left), window.get(s.charAt(left)) - 1);
        if (tmap.containsKey(s.charAt(left)) && window.get(s.charAt(left)) < tmap.get(s.charAt(left))) {
          have--;
        }
        left++;
      }
    }

    if (resultLength == Integer.MAX_VALUE) {
      return "";
    } else {
      return s.substring(result[0], result[1] + 1);
    }

  }
}
