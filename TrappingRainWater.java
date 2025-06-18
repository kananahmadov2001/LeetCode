public class TrappingRainWater {
  public static void main(String[] args) {
    int[] height = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
    TrappingRainWater solution = new TrappingRainWater();
    int result = solution.trap(height);
    System.out.println(result);
  }

  // Brute Force METHOD
  // public int trap(int[] height) {
  // if (height.length == 0)
  // return 0;
  // int result = 0;
  // for (int i = 0; i < height.length; i++) {
  // int maxLeft = height[i];
  // int maxRight = height[i];
  // for (int j = 0; j < i; j++) {
  // maxLeft = Math.max(maxLeft, height[j]);
  // }
  // for (int j = i + 1; j < height.length; j++) {
  // maxRight = Math.max(maxRight, height[j]);
  // }
  // result += Math.min(maxLeft, maxRight) - height[i]; // main equation
  // }
  // return result;
  // }

  // Two Pointers METHOD
  public int trap(int[] height) {
    if (height.length == 0)
      return 0;
    int result = 0;
    int left = 0;
    int right = height.length - 1;
    int leftMax = height[left];
    int rightMax = height[right];
    while (left < right) {
      if (leftMax < rightMax) {
        left++;
        leftMax = Math.max(leftMax, height[left]);
        result += leftMax - height[left];
      } else {
        right--;
        rightMax = Math.max(rightMax, height[right]);
        result += rightMax - height[right];
      }
    }
    return result;
  }
}