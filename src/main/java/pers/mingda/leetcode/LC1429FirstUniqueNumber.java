package pers.mingda.leetcode;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class LC1429FirstUniqueNumber {
}

class LC1429FirstUnique {

  private final Map<Integer, Integer> numCount;
  private final Deque<Integer> queue;

  public LC1429FirstUnique(int[] nums) {
    this.numCount = new HashMap<>();
    this.queue = new ArrayDeque<>();
    for (int num: nums) {
      add(num);
    }
  }

  public int showFirstUnique() {
    while (!queue.isEmpty() && numCount.get(queue.peek()) > 1) {
      queue.removeFirst();
    }
    return queue.isEmpty() ? -1 : queue.peek();
  }

  public void add(int value) {
    queue.addLast(value);
    int count = numCount.getOrDefault(value, 0);
    numCount.put(value, count + 1);
  }
}

/**
 * Your FirstUnique object will be instantiated and called as such:
 * FirstUnique obj = new FirstUnique(nums);
 * int param_1 = obj.showFirstUnique();
 * obj.add(value);
 */