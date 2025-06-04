import java.util.Arrays;
import java.util.HashMap;

class ValidAnagram {

  public static void main(String[] args) {
    String string1 = "anagram";
    String string2 = "nagaram";
    ValidAnagram VA = new ValidAnagram();
    boolean result = VA.isAnagram(string1, string2);
    System.out.println("answer is " + result);
  }

  // ----------------- HashMap Method

  public boolean isAnagram(String s, String t) {

    HashMap<Character, Integer> map1 = new HashMap<>();
    HashMap<Character, Integer> map2 = new HashMap<>();

    char[] charArrayS = s.toCharArray();
    char[] charArrayT = t.toCharArray();

    for (int i = 0; i < charArrayS.length; i++) {
      map1.put(charArrayS[i], map1.getOrDefault(charArrayS[i], 0) + 1);
    }

    for (int i = 0; i < charArrayT.length; i++) {
      map2.put(charArrayT[i], map2.getOrDefault(charArrayT[i], 0) + 1);
    }

    if (map1.equals(map2)) {
      return true;
    }

    return false;
  }

  // ----------------- Sorting Method

  // public boolean isAnagram(String s, String t) {
  // char[] sa = s.toCharArray();
  // char[] ta = t.toCharArray();
  // if (sa.length != ta.length) {
  // return false;
  // }

  // Arrays.sort(sa);
  // Arrays.sort(ta);
  // for (int i = 0; i < sa.length; i++) {
  // if (sa[i] != ta[i]) {
  // return false;
  // }
  // }

  // return true;
  // }

}
