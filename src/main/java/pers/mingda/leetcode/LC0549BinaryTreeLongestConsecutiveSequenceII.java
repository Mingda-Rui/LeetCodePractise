package pers.mingda.leetcode;

public class LC0549BinaryTreeLongestConsecutiveSequenceII {
}

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class LC0549Solution {

  private int maxLen = 0;

  public int longestConsecutive(TreeNode root) {
    longestSingleSideCon(root);
    return maxLen;
  }

  private LC0549Result longestSingleSideCon(TreeNode node) {
    if (node == null) {
      return new LC0549Result(0, 0);
    }
    LC0549Result left = longestSingleSideCon(node.left);
    LC0549Result right = longestSingleSideCon(node.right);

    int leftInc = (node.left != null && node.left.val + 1== node.val) ? left.inc() + 1 : 1;
    int leftDec = (node.left != null && node.left.val - 1 == node.val) ? left.dec() + 1 : 1;
    int rightInc = (node.right != null && node.right.val + 1 == node.val) ? right.inc() + 1 : 1;
    int rightDec = (node.right != null && node.right.val - 1 == node.val) ? right.dec() + 1 : 1;

    int maxWithNode = Math.max(leftInc + rightDec, leftDec + rightInc) - 1;
    maxLen = Math.max(maxLen, maxWithNode);

    return new LC0549Result(Math.max(leftInc, rightInc), Math.max(leftDec, rightDec));
  }
}

record LC0549Result(int inc, int dec) {}