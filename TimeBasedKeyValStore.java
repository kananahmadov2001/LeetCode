import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TimeBasedKeyValStore {

  private Map<String, List<Pair<String, Integer>>> map;

  public TimeBasedKeyValStore() {
    map = new HashMap<>();
  }

  public void set(String key, String value, int timestamp) {
    map.putIfAbsent(key, new ArrayList<>());
    map.get(key).add(new Pair<>(value, timestamp));
  }

  public String get(String key, int timestamp) {
    if (!map.containsKey(key)) {
      return "";
    }

    List<Pair<String, Integer>> list = map.get(key); // list of (value, timestamp) pairs for the key
    int left = 0, right = list.size() - 1;
    String result = "";

    while (left <= right) {
      int mid = left + (right - left) / 2;
      if (list.get(mid).getValue() <= timestamp) {
        result = list.get(mid).getKey();
        left = mid + 1;
      } else {
        right = mid - 1;
      }
    }
    // ----------- if we want linear search:
    // for (Pair<String, Integer> pair : list) {
    // if (pair.getValue() <= timestamp) {
    // result = pair.getKey(); // update to latest valid value
    // } else {
    // break;
    // }
    // }
    return result;
  }

  // Simple Pair class implementation
  class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
      this.key = key;
      this.value = value;
    }

    public K getKey() {
      return key;
    }

    public V getValue() {
      return value;
    }
  }
}
