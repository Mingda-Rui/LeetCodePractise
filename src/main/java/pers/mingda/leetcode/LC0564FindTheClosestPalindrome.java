package pers.mingda.leetcode;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;

public class LC0564FindTheClosestPalindrome {
}

class LC0564Solution {
  public String nearestPalindromic(String n) {
    long num = Long.parseLong(n);
    List<Long> candidates = getCandidates(n);

    long result = Long.MAX_VALUE;
    long minDiff = Long.MAX_VALUE;
    for (long candidate : candidates) {
      if (candidate == num) {
        continue;
      }
      long diff = Math.abs(num - candidate);
      if (minDiff > diff || (minDiff == diff && candidate < result)) {
        result = candidate;
        minDiff = diff;
      }
    }
    return String.valueOf(result);
  }

  private List<Long> getCandidates(String n) {
    int digits = n.length();
    boolean isEvenDigits = digits % 2 == 0;
    long firstHalf = Long.parseLong(n.substring(0, digits / 2) + (isEvenDigits ? "" : n.substring(digits / 2, digits / 2 + 1)));

    List<Long> candidates = new ArrayList<>();
    candidates.add(mirrorByFirstHalf(firstHalf, isEvenDigits));
    candidates.add(mirrorByFirstHalf(firstHalf + 1, isEvenDigits));
    candidates.add(mirrorByFirstHalf(firstHalf - 1, isEvenDigits));
    candidates.add((long) Math.pow(10, digits - 1) - 1);
    candidates.add((long) Math.pow(10, digits) + 1);
    return candidates;
  }

  private long mirrorByFirstHalf(long firstHalf, boolean isEven) {
    long result = firstHalf;
    if (!isEven) {
      firstHalf /= 10;
    }
    while (firstHalf != 0) {
      result *= 10;
      result += (firstHalf % 10);
      firstHalf /= 10;
    }
    return result;
  }
}