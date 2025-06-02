import java.util.Arrays;

public class KokoEatingBananas {
  public static void main(String[] args) {
    int[] piles = { 12, 24, 34, 43, 45, 67, 80 };
    int h = 8;
    KokoEatingBananas keb = new KokoEatingBananas();
    int result = keb.minEatingSpeed(piles, h);
    System.out.println(result);
  }

  public int minEatingSpeed(int[] piles, int h) {
    int left = 1;
    int right = Arrays.stream(piles).max().getAsInt();
    int result = right;

    while (left <= right) {
      int k = left + (right - left) / 2;
      int fullTime = 0;
      for (int pile : piles) {
        fullTime += Math.ceil((double) pile / k);
      }
      if (fullTime <= h) {
        result = k;
        right = k - 1;
      } else {
        left = k + 1;
      }
    }

    return result;
  }

}
