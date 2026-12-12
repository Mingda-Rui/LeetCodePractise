package pers.mingda.leetcode;

import java.util.List;

public class LC1428LeftmostColumnWithAtLeastAOne {
}

/**
 * // This is the BinaryMatrix's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface BinaryMatrix {
 *     public int get(int row, int col) {}
 *     public List<Integer> dimensions {}
 * };
 */

class LC1428Solution {
  public int leftMostColumnWithOne(LC1428BinaryMatrix binaryMatrix) {
    List<Integer> dimensions = binaryMatrix.dimensions();
    int rows = dimensions.get(0);
    int cols = dimensions.get(1);
    int firstOne = cols - 1;
    boolean foundOne = false;
    for (int i = 0; i < rows; i++) {
      if (binaryMatrix.get(i, firstOne) == 0) {
        continue;
      }
      int firstOneInRow = findFirstOne(i, 0, firstOne, binaryMatrix);
      if (firstOneInRow != -1) {
        foundOne = true;
        firstOne = Math.min(firstOne, firstOneInRow);
      }
    }
    return foundOne ? firstOne : -1;
  }

  private int findFirstOne(int row, int start, int end, LC1428BinaryMatrix binaryMatrix) {
    while (start != end) {
      int mid = (start + end) / 2;
      if (binaryMatrix.get(row, mid) == 0) {
        start = mid + 1;
      } else {
        end = mid;
      }
    }
    return start == 0 && binaryMatrix.get(row, 0) == 0 ? -1 : start;
  }
}

interface LC1428BinaryMatrix{
  int get(int row, int col);
  List<Integer> dimensions();
}