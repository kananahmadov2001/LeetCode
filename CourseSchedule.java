import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CourseSchedule {
  private Map<Integer, List<Integer>> map = new HashMap<>(); // adjacency list to represent the graph of course prereqs
  private Set<Integer> visit = new HashSet<>(); // set to detect cycles

  public boolean canFinish(int numCourses, int[][] prerequisites) {
    for (int i = 0; i < numCourses; i++) {
      map.put(i, new ArrayList<>());
    }
    for (int[] prereq : prerequisites) {
      map.get(prereq[0]).add(prereq[1]);
    }

    for (int i = 0; i < numCourses; i++) {
      if (!dfs(i))
        return false;
    }

    return true;
  }

  private boolean dfs(int course) {
    if (visit.contains(course))
      return false;
    if (map.get(course).isEmpty())
      return true;

    visit.add(course);
    for (int pre : map.get(course)) {
      if (!dfs(pre))
        return false;
    }

    visit.remove(course);
    map.get(course).clear();
    return true;
  }
}
