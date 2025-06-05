import java.util.Arrays;

public class PermutationInString {

  public static void main(String[] args) {
    String s1 = "nk";
    String s2 = "abcdabnkgtjebngjk";
    PermutationInString ps = new PermutationInString();
    boolean result = ps.checkInclusion(s1, s2);
    System.out.println(result);
  }

  // -------- Brute-Force Method

  // public boolean checkInclusion(String s1, String s2) {
  // char[] char_s1 = s1.toCharArray();
  // Arrays.sort(char_s1);
  // String s1_sorted = new String(char_s1);

  // for (int i = 0; i < s2.length(); i++) {
  // for (int j = i; j < s2.length(); j++) {
  // char[] char_s2 = s2.substring(i, j + 1).toCharArray();
  // Arrays.sort(char_s2);
  // String s2_sorted = new String(char_s2);

  // if (s1_sorted.equals(s2_sorted))
  // return true;
  // }
  // }
  // return false;
  // }

  // -------- Sliding Window Method

  public boolean checkInclusion(String s1, String s2) {
    if (s1.length() > s2.length())
      return false;

    int[] s1_count = new int[26];
    int[] s2_window_count = new int[26];

    for (int i = 0; i < s1.length(); i++) {
      s1_count[s1.charAt(i) - 'a']++;
      s2_window_count[s2.charAt(i) - 'a']++;
    }

    if (Arrays.equals(s1_count, s2_window_count))
      return true;

    for (int i = s1.length(); i < s2.length(); i++) {
      s2_window_count[s2.charAt(i) - 'a']++;
      s2_window_count[s2.charAt(i - s1.length()) - 'a']--;
      if (Arrays.equals(s1_count, s2_window_count))
        return true;
    }
    return false;
  }

}
