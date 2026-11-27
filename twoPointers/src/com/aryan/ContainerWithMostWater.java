package com.aryan;

public class ContainerWithMostWater {
  public static void main(String[] args) {
//    int[] height = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
//    int[] height = new int[]{4, 3, 2, 1, 4};
    int[] height = new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
    int result = maxAreaTwoPointers(height);
    System.out.println(result);
  }

  public static int maxAreaBruteForce(int[] height) {
    int n = height.length;
    int ans = 0;

    for (int i = 0; i < n - 1; i++) {
      for (int j = i + 1; j < n; j++) {
        int l = j - i;
        int b = Math.min(height[i], height[j]);
        int area = l * b;
        ans = Math.max(ans, area);
      }
    }
    return ans;
  }

  public static int maxAreaTwoPointers(int[] height) {
    int n = height.length, ans = 0;
    int l = 0, r = n - 1;

    while (l < r) {
      ans = Math.max(ans, (r - l) * Math.min(height[l], height[r]));
      if (height[l] <= height[r]) l++;
      else r--;
    }

    return ans;
  }
}

/**
 * brute force:
 * ============
 * T.C -> O(n^2)
 * S.C -> O(1)
 * optimal approach:
 * =================
 * T.C -> O(n)
 * S.C -> O(1)
 *
 */

