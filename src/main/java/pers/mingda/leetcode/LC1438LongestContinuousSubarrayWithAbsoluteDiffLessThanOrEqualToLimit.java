package pers.mingda.leetcode;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.TreeMap;

public class LC1438LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLimit {
}

class LC1438Solution {
  public int longestSubarray(int[] nums, int limit) {
    Comparator<LC1438Item> itemComparator = Comparator.comparingInt(LC1438Item::val);
    PriorityQueue<LC1438Item> minHeap = new PriorityQueue<>(itemComparator);
    PriorityQueue<LC1438Item> maxHeap = new PriorityQueue<>(itemComparator.reversed());

    int left = 0;
    int longest = 0;
    for (int right = 0; right < nums.length; right++) {
      LC1438Item curr = new LC1438Item(nums[right], right);
      minHeap.add(curr);
      maxHeap.add(curr);
      while (!isWithinLimit(minHeap, maxHeap, limit)) {
        while (!minHeap.isEmpty() && minHeap.peek().index() <= left) {
          minHeap.remove();
        }
        while(!maxHeap.isEmpty() && maxHeap.peek().index() <= left) {
          maxHeap.remove();
        }
        left++;
      }
      longest = Math.max(longest, right - left + 1);
    }
    return longest;
  }

  private boolean isWithinLimit(PriorityQueue<LC1438Item> minHeap, PriorityQueue<LC1438Item> maxHeap, int limit) {
    return getAbsDiff(minHeap, maxHeap) <= limit;
  }

  private int getAbsDiff(PriorityQueue<LC1438Item> minHeap, PriorityQueue<LC1438Item> maxHeap) {
    if (minHeap.isEmpty() || maxHeap.isEmpty()) {
      return -1;
    }
    return maxHeap.peek().val() - minHeap.peek().val();
  }
}

record LC1438Item(int val, int index) {}

class LC1438TreeMapSolution {
  public int longestSubarray(int[] nums, int limit) {
    TreeMap<Integer, Integer> treeMap = new TreeMap<>();
    int left = 0;
    int longest = 0;
    for (int right = 0; right < nums.length; right++) {
      int num = nums[right];
      int count = treeMap.getOrDefault(num, 0);
      treeMap.put(num, count + 1);
      while (treeMap.lastKey() - treeMap.firstKey() > limit) {
        int toRemove = nums[left];
        int leftCount = treeMap.get(toRemove);
        if (leftCount == 1) {
          treeMap.remove(toRemove);
        } else {
          treeMap.put(toRemove, leftCount - 1);
        }
        left++;
      }
      longest = Math.max(longest, right - left + 1);
    }
    return longest;
  }
}

class LC1438MonotonicStackSolution {
  public int longestSubarray(int[] nums, int limit) {
    Deque<Integer> maxQueue = new ArrayDeque<>();
    Deque<Integer> minQueue = new ArrayDeque<>();

    int left = 0;
    int longest = 0;
    for (int right = 0; right < nums.length; right++) {
      int num = nums[right];
      while (!maxQueue.isEmpty() && maxQueue.peekLast() < num) {
        maxQueue.removeLast();
      }
      maxQueue.addLast(num);
      while (!minQueue.isEmpty() && minQueue.peekLast() > num) {
        minQueue.removeLast();
      }
      minQueue.addLast(num);

      while (!maxQueue.isEmpty() && !minQueue.isEmpty() && maxQueue.peekFirst() - minQueue.peekFirst() > limit) {
        int toRemove = nums[left];
        if (maxQueue.peekFirst() == toRemove) {
          maxQueue.removeFirst();
        }
        if (minQueue.peekFirst() == toRemove) {
          minQueue.removeFirst();
        }
        left++;
      }
      longest = Math.max(longest, right - left + 1);
    }

    return longest;
  }
}