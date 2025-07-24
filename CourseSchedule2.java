import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CourseSchedule2 {
  private Map<Integer, List<Integer>> map = new HashMap<>(); // adjacency list
  private Set<Integer> visiting = new HashSet<>(); // tracking current DFS path
  private Set<Integer> visited = new HashSet<>(); // tracking fully processed nodes
  private List<Integer> result = new ArrayList<>(); // course ordering

  public int[] findOrder(int numCourses, int[][] prerequisites) {
    for (int i = 0; i < numCourses; i++) {
      map.put(i, new ArrayList<>());
    }
    for (int[] prereq : prerequisites) {
      map.get(prereq[0]).add(prereq[1]);
    }

    // run DFS on each course
    for (int i = 0; i < numCourses; i++) {
      if (!dfs(i))
        return new int[0];
    }

    // convert result list to array (reversed)
    int[] order = new int[numCourses];
    for (int i = 0; i < numCourses; i++) {
      order[i] = result.get(i);
    }
    return order;
  }

  private boolean dfs(int course) {
    if (visiting.contains(course))
      return false;
    if (visited.contains(course))
      return true;

    visiting.add(course);
    for (int pre : map.get(course)) {
      if (!dfs(pre))
        return false;
    }
    visiting.remove(course);
    visited.add(course);
    result.add(course);
    return true;
  }

}
