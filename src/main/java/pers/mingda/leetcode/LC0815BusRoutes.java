package pers.mingda.leetcode;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class LC0815BusRoutes {
}

class LC0815Solution {
  public int numBusesToDestination(int[][] routes, int source, int target) {
    if (source == target) {
      return 0;
    }
    Map<Integer, Set<Integer>> stopToRoute = new HashMap<>();
    for (int i = 0; i < routes.length; i++) {
      for (int stop : routes[i]) {
        stopToRoute.computeIfAbsent(stop, k -> new HashSet<>()).add(i);
      }
    }

    if (!stopToRoute.containsKey(source) || !stopToRoute.containsKey(target)) {
      return -1;
    }
    int busChange = 1;
    Queue<Integer> routeQ = new ArrayDeque<>();
    Set<Integer> seenRoute = new HashSet<>();
    for (int r : stopToRoute.remove(source)) {
      routeQ.add(r);
      seenRoute.add(r);
    }

    while (!routeQ.isEmpty()) {
      int size = routeQ.size();
      for (int i = 0; i < size; i++) {
        int route = routeQ.remove();
        for (int stop : routes[route]) {
          if (stop == target) {
            return busChange;
          }

          if (!stopToRoute.containsKey(stop)) {
            continue;
          }
          for (int nextRoute : stopToRoute.remove(stop)) {
            if (seenRoute.contains(nextRoute)) {
              continue;
            }
            seenRoute.add(nextRoute);
            routeQ.add(nextRoute);
          }
        }
      }
      busChange++;
    }
    return -1;
  }
}