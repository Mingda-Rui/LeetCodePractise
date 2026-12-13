package pers.mingda.leetcode;

import java.util.HashSet;
import java.util.Set;

public class LC0827MakingALargeIsland {
}

class LC0827UnionFindSolution {
  public int largestIsland(int[][] grid) {
    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    int m = grid.length;
    int n = grid[0].length;
    int maxLandNoChange = 0;

    UnionFind uf = new UnionFind(m * n);

    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (grid[i][j] == 0) {
          continue;
        }
        int flattenedI = flattenIndex(i, j, n);
        for (int[] dir : directions) {
          int nextI = i + dir[0];
          int nextJ = j + dir[1];
          if (nextI < 0 || nextI >= m || nextJ < 0 || nextJ >= n) {
            continue;
          }
          if (grid[nextI][nextJ] == 1) {
            uf.union(flattenedI, flattenIndex(nextI, nextJ, n));
          }
        }
        maxLandNoChange = Math.max(maxLandNoChange, uf.getSize(flattenedI));
      }
    }

    int maxLand = 0;
    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (grid[i][j] == 1) {
          continue;
        }

        int land = 1;
        Set<Integer> parents = new HashSet<>();
        for (int[] dir : directions) {
          int nextI = i + dir[0];
          int nextJ = j + dir[1];
          if (nextI < 0 || nextI >= m || nextJ < 0 || nextJ >= n) {
            continue;
          }
          if (grid[nextI][nextJ] == 0) {
            continue;
          }
          int parent = uf.find(flattenIndex(nextI, nextJ, n));
          if (parents.contains(parent)) {
            continue;
          }
          parents.add(parent);
          land += uf.getSize(parent);
        }
        maxLand = Math.max(maxLand, land);
      }
    }

    return Math.max(maxLand, maxLandNoChange);
  }

  private int flattenIndex(int i, int j, int n) {
    return i * n + j;
  }
}

class UnionFind {

  private final int[] parents;
  private final int[] sizes;

  public UnionFind(int size) {
    this.parents = new int[size];
    this.sizes = new int[size];
    for (int i = 0; i < size; i++) {
      parents[i] = i;
      sizes[i] = 1;
    }
  }

  public void union(int n1, int n2) {
    int p1 = find(n1);
    int p2 = find(n2);

    if (p1 == p2) {
      return;
    }

    if (sizes[p1] < sizes[p2]) {
      parents[p1] = p2;
      sizes[p2] += sizes[p1];
    } else {
      parents[p2] = p1;
      sizes[p1] += sizes[p2];
    }
  }

  public int getSize(int num) {
    return sizes[find(num)];
  }

  public int find(int num) {
    if (parents[num] != num) {
      parents[num] = find(parents[num]);
    }
    return parents[num];
  }
}