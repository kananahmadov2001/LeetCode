import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagrams {

  public static void main(String[] args) {
    String[] strs = { "eat", "tea", "bat", "tan", "nat" };
    GroupAnagrams ga = new GroupAnagrams();
    List<List<String>> result = ga.groupAnagrams(strs);
    System.out.println(result);
  }

  // ----------------- Brute-Force Method (which uses my ValidAnagram function)

  // public List<List<String>> groupAnagrams(String[] strs) {
  // List<List<String>> result = new ArrayList<>();
  // for (String word : strs) {
  // boolean placed = false;
  // for (List<String> group : result) {
  // if (isAnagram(word, group.get(0))) {
  // group.add(word);
  // placed = true;
  // break;
  // }
  // }
  // if (!placed) {
  // List<String> newGroup = new ArrayList<>();
  // newGroup.add(word);
  // result.add(newGroup);
  // }
  // }
  // return result;
  // }

  // public boolean isAnagram(String s, String t) {

  // HashMap<Character, Integer> map1 = new HashMap<>();
  // HashMap<Character, Integer> map2 = new HashMap<>();
  // char[] charArrayS = s.toCharArray();
  // char[] charArrayT = t.toCharArray();

  // for (int i = 0; i < charArrayS.length; i++) {
  // map1.put(charArrayS[i], map1.getOrDefault(charArrayS[i], 0) + 1);
  // }
  // for (int i = 0; i < charArrayT.length; i++) {
  // map2.put(charArrayT[i], map2.getOrDefault(charArrayT[i], 0) + 1);
  // }
  // if (map1.equals(map2)) {
  // return true;
  // }

  // return false;
  // }

  // ----------------- Sorting Method

  public List<List<String>> groupAnagrams(String[] strs) {
    HashMap<String, List<String>> map = new HashMap<>();
    for (String word : strs) {
      char[] chars = word.toCharArray();
      Arrays.sort(chars);
      String sortedKey = new String(chars);
      if (!map.containsKey(sortedKey)) {
        map.put(sortedKey, new ArrayList<>());
      }
      map.get(sortedKey).add(word);
    }
    return new ArrayList<>(map.values());
  }

}