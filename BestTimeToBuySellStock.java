public class BestTimeToBuySellStock {

  public static void main(String[] args) {
    int[] prices = { 7, 1, 5, 3, 6, 4 };
    BestTimeToBuySellStock bts = new BestTimeToBuySellStock();
    int result = bts.maxProfit(prices);
    System.out.println(result);
  }

  // ----------------- Brute Force Method

  // public int maxProfit(int[] prices) {
  // int diff = 0;
  // int result = 0;
  // for (int i = 0; i < prices.length; i++) {
  // for (int j = i + 1; j < prices.length; j++) {
  // if (prices[j] > prices[i]) {
  // diff = prices[j] - prices[i];
  // result = Math.max(result, diff);
  // }
  // }
  // }
  // return result;
  // }

  // ----------------- Sliding-Window Method

  public int maxProfit(int[] prices) {
    int left = 0;
    int right = 1;
    int result = 0;

    while (right < prices.length) {
      if (prices[right] > prices[left]) {
        int difference = prices[right] - prices[left];
        result = Math.max(result, difference);
      } else {
        left = right;
      }
      right++;
    }
    return result;
  }

}
