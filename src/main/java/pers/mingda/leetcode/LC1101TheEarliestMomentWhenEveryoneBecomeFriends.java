package pers.mingda.leetcode;

import java.util.Arrays;
import java.util.Comparator;

public class LC1101TheEarliestMomentWhenEveryoneBecomeFriends {
}

class LC1101Solution {
  public int earliestAcq(int[][] logs, int n) {
    Arrays.sort(logs, Comparator.comparingInt(l -> l[0]));
    LC1101UnionFind uf = new LC1101UnionFind(n);
    for (int[] log : logs) {
      uf.union(log[1], log[2]);
      if (uf.getGroups() == 1) {
        return log[0];
      }
    }
    return -1;
  }
}

class LC1101UnionFind {

  private final int[] parent;
  private final int[] size;
  private int groups;

  public LC1101UnionFind(int n) {
    this.parent = new int[n];
    this.size = new int[n];
    this.groups = n;
    for (int i = 0; i < n; i++) {
      parent[i] = i;
      size[i] = 1;
    }
  }

  public void union(int n1, int n2) {
    int p1 = find(n1);
    int p2 = find(n2);
    if (p1 == p2) {
      return;
    }

    if (size[p1] > size[p2]) {
      parent[p2] = p1;
      size[p1]++;
    } else {
      parent[p1] = p2;
      size[p2]++;
    }
    groups--;
  }

  public int find(int n) {
    if (parent[n] != n) {
      parent[n] = find(parent[n]);
    }
    return parent[n];
  }

  public int getGroups() {
    return groups;
  }
}