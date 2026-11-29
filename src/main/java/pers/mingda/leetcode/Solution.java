package pers.mingda.leetcode;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Solution {
  public void test() {
    BlockingQueue<String> jobs = new ArrayBlockingQueue<>(2);
    new Thread(() -> {
      try {
        jobs.put("A");
        jobs.put("B"); jobs.put("C");
      } catch (InterruptedException ignored) {} }).start();
    new Thread(() -> {
      try { System.out.println(jobs.take()); Thread.sleep(500); System.out.println(jobs.take()); } catch (InterruptedException ignored) {} }).start();
  }
}

