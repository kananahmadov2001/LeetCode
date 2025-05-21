import java.util.HashMap;

class ContainsDuplicate {

  public static void main(String[] args) {
    int[] nums = { 1, 2, 3, 3, 4 };
    ContainsDuplicate CD = new ContainsDuplicate();
    boolean result = CD.containsDuplicate(nums);
    System.out.println("answer is " + result);

  }

  // ----------------- HashMap Method

  public boolean containsDuplicate(int[] nums) {

    HashMap<Integer, Boolean> map = new HashMap<>();

    for (int num : nums) {
      if (map.containsKey(num)) {
        return true;
      }
      map.put(num, true);
    }
    return false;
  }

}
