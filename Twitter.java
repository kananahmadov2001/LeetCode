import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Twitter {

  private Map<Integer, Set<Integer>> followMap;
  private Map<Integer, List<int[]>> tweetMap;
  private int time;

  public Twitter() {
    followMap = new HashMap<>();
    tweetMap = new HashMap<>();
    time = 0;
  }

  public void postTweet(int userId, int tweetId) {
    tweetMap.putIfAbsent(userId, new ArrayList<>());
    tweetMap.get(userId).add(new int[] { time++, tweetId });
  }

  public List<Integer> getNewsFeed(int userId) {
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]); // maxheap
    // add user's own tweets to the heap if they have any
    if (tweetMap.containsKey(userId)) {
      for (int[] tweet : tweetMap.get(userId)) {
        pq.offer(tweet);
      }
    }
    // get the list of users that the user is following (or an empty set if none)
    // and add their tweets to the heap
    Set<Integer> followees = followMap.getOrDefault(userId, new HashSet<>());
    for (int followeeId : followees) {
      if (tweetMap.containsKey(followeeId)) {
        for (int[] tweet : tweetMap.get(followeeId)) {
          pq.offer(tweet);
        }
      }
    }
    // the result list to hold the top 10 tweetIds
    List<Integer> res = new ArrayList<>();
    int count = 0;
    while (!pq.isEmpty() && count < 10) {
      res.add(pq.poll()[1]); // pq.poll()[0] would have the timestamp
      count++;
    }
    return res;
  }

  public void follow(int followerId, int followeeId) {
    if (followerId != followeeId) {
      followMap.putIfAbsent(followerId, new HashSet<>());
      followMap.get(followerId).add(followeeId);
    }
  }

  public void unfollow(int followerId, int followeeId) {
    if (followMap.containsKey(followerId)) {
      followMap.get(followerId).remove(followeeId);
    }
  }
}