package pers.mingda;

import java.util.TreeMap;

public class LC0729MyCalendarI {
}

class LC0729MyCalendar {

  private final TreeMap<Integer, Integer> treeMap;

  public LC0729MyCalendar() {
    this.treeMap = new TreeMap<>();
  }

  public boolean book(int startTime, int endTime) {
    if (treeMap.floorEntry(startTime) != null && treeMap.floorEntry(startTime).getValue() > startTime) {
      return false;
    }
    if (treeMap.ceilingEntry(startTime) != null && treeMap.ceilingEntry(startTime).getKey() < endTime) {
      return false;
    }
    treeMap.put(startTime, endTime);
    return true;
  }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */