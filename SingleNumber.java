public class SingleNumber {
  public int singleNumber(int[] nums) {
    // Set<Integer> seen = new HashSet<>();
    // for (int num : nums){
    // if (!seen.contains(num)) seen.add(num);
    // else seen.remove(num);
    // }
    // for(int num : seen) return num;
    // return -1;
    int single = 0;
    for (int num : nums) {
      single = single ^ num;
    }
    return single;
  }
}
