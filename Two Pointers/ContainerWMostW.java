import java.util.List;

public class ContainerWMostW {
  public static void main(String[] args) {
    int[] height = { 1, 2, 3, 4, 5, 5, 1 };
    ContainerWMostW cwmw = new ContainerWMostW();
    int result = cwmw.maxArea(height);
    System.out.println(result);
  }

  public int maxArea(int[] height) {
    int result = 0;
    int left = 0;
    int right = height.length - 1;

    while (left < right) {
      result = Math.max(result, (right - left) * Math.min(height[left], height[right]));
      if (height[left] <= height[right]) {
        left++;
      } else {
        right--;
      }
    }

    return result;
  }

}
