import java.util.Arrays;

public class CoinChange {
  public int coinChange(int[] coins, int amount) {
    int[] dp = new int[amount + 1]; // dp array will store the minimum number of coins needed to make amount i
    Arrays.fill(dp, amount + 1); // initialize all values with amount+1 (acts like infinity)
    dp[0] = 0; // base case

    for (int i = 1; i <= amount; i++) {
      for (int coin : coins) {
        if (i - coin >= 0) {
          dp[i] = Math.min(dp[i], dp[i - coin] + 1);
        }
      }
    }

    if (dp[amount] > amount)
      return -1;
    else
      return dp[amount];
  }
}
