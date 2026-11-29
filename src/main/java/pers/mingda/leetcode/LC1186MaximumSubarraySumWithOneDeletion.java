package pers.mingda.leetcode;

public class LC1186MaximumSubarraySumWithOneDeletion {
}

class LC1186KadaneAlgorithmSolution {
  public int maximumSum(int[] arr) {
    int n = arr.length;
    int result = Integer.MIN_VALUE;
    int[] leftMax = new int[n];
    for (int i = 0; i < n; i++) {
      int prevMaxSum = i == 0 ? 0 : leftMax[i - 1];
      leftMax[i] = Math.max(arr[i], prevMaxSum + arr[i]);
      result = Math.max(result, leftMax[i]);
    }

    int[] rightMax = new int[n];
    for (int i = n - 1; i >= 0; i--) {
      int postMaxSum = i == n - 1 ? 0 : rightMax[i + 1];
      rightMax[i] = Math.max(arr[i], postMaxSum + arr[i]);
    }

    for (int i = 1; i < n - 1; i++) {
      int withoutI = leftMax[i - 1] + rightMax[i + 1];
      result = Math.max(result, withoutI);
    }
    return result;
  }
}

class LC1186DpSolution {
  public int maximumSum(int[] arr) {
    int n = arr.length;
    int noDelete = arr[0];
    int oneDelete = 0;
    int result = arr[0];
    for (int i = 1; i < n; i++) {
      oneDelete = Math.max(noDelete, oneDelete + arr[i]);
      noDelete = Math.max(arr[i], arr[i] + noDelete);

      int max = Math.max(noDelete, oneDelete);
      result = Math.max(result, max);
    }

    return result;
  }
}