public class ValidPalindrome {
  public static void main(String[] args) {
    String s = "323nanan323, 323nanan323";
    ValidPalindrome vp = new ValidPalindrome();
    boolean result = vp.isPalindrome(s);
    System.out.println(result);
  }

  public boolean isPalindrome(String s) {
    String alphanumeric = s.replaceAll("[^a-zA-Z0-9]", "");
    String lowerS = alphanumeric.toLowerCase();

    int left = 0;
    int right = lowerS.length() - 1;
    while (left < right) {
      if (lowerS.charAt(left) != lowerS.charAt(right)) {
        return false;
      }
      left++;
      right--;
    }
    return true;
  }

}