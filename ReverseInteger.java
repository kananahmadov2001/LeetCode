public class ReverseInteger {
  public int reverse(int x) {
    String str = Integer.toString(x);
    boolean isNegative = str.charAt(0) == '-';
    if (isNegative)
      str = str.substring(1);
    char[] chars = str.toCharArray();

    int left = 0;
    int right = chars.length - 1;
    while (left < right) {
      char temp = chars[left];
      chars[left] = chars[right];
      chars[right] = temp;
      left++;
      right--;
    }

    String reversedStr = new String(chars);
    if (isNegative) {
      reversedStr = "-" + reversedStr;
    }

    try {
      return Integer.parseInt(reversedStr);
    } catch (NumberFormatException e) {
      return 0; // Overflow occurred
    }
  }
}
