package pers.mingda.leetcode;

import java.util.HashMap;
import java.util.Map;

public class LC0220ContainsDuplicateIII {
}

class LC0220Solution {
  public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
    Map<Integer, Integer> map = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      int num = nums[i];
      int bucketSize = Math.max(valueDiff, 1);
      int bucketId = Math.floorDiv(num, bucketSize);
      if (map.containsKey(bucketId)) {
        return true;
      } else if (map.containsKey(bucketId + 1) && Math.abs(map.get(bucketId + 1) - num) <= valueDiff) {
        return true;
      } else if (map.containsKey(bucketId - 1) && Math.abs(map.get(bucketId - 1) - num) <= valueDiff) {
        return true;
      }
      map.put(bucketId, num);
      if (i - indexDiff >= 0) {
        map.remove(Math.floorDiv(nums[i - indexDiff], bucketSize));
      }
    }
    return false;
  }
}