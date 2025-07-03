import java.util.Arrays;

public class TaskScheduler {
  public int leastInterval(char[] tasks, int n) {
    int[] count = new int[26];
    for (char task : tasks) {
      count[task - 'A']++;
    }

    Arrays.sort(count);
    int mostSeen = count[25];
    int numIdle = (mostSeen - 1) * n;

    for (int i = 24; i >= 0; i--) {
      numIdle = numIdle - Math.min(mostSeen - 1, count[i]);
    }
    return Math.max(0, numIdle) + tasks.length;
  }
}
