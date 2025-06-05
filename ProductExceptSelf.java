import java.util.Arrays;

public class ProductExceptSelf {

  public static void main(String[] args) {
    int[] nums = { 1, 2, 3, 4, 5 };
    ProductExceptSelf pes = new ProductExceptSelf();
    int[] result = pes.productExceptSelf(nums);
    System.out.println("Resulting Array is " + Arrays.toString(result));
  }

  public int[] productExceptSelf(int[] nums) {
    int[] left = new int[nums.length];
    int[] right = new int[nums.length];
    int[] result = new int[nums.length];
    int left_product = 1;
    int right_product = 1;

    for (int i = 0; i < nums.length; i++) {
      left[i] = left_product;
      left_product = left_product * nums[i];
    }

    for (int i = nums.length - 1; i >= 0; i--) {
      right[i] = right_product;
      right_product = right_product * nums[i];
    }

    for (int i = 0; i < nums.length; i++) {
      result[i] = left[i] * right[i];
    }

    return result;
  }

}
