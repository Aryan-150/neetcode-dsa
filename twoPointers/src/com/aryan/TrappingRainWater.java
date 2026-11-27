package com.aryan;

public class TrappingRainWater {
  public static void main(String[] args) {

  }

  public static int tapWaterBruteForce(int[] height) {
    int res = 0;
    int n = height.length;

    for (int i = 0; i < n; i++) {
      int leftMax = height[i];
      int rightMax = height[i];

      // compute the leftMax:
      for (int j = 0; j < i; j++) {
        leftMax = Math.max(leftMax, height[j]);
      }

      // compute the rightMax:
      for (int j = i + 1; j < n; j++) {
        rightMax = Math.max(rightMax, height[j]);
      }

      res += Math.min(leftMax, rightMax) - height[i];
    }
    return res;
  }

  public static int tapWaterPrefixSuffix(int[] height) {
    int n = height.length;

    int[] leftMax = new int[n];
    int[] rightMax = new int[n];

    // pre-compute the leftMax:
    leftMax[0] = height[0];
    for (int i = 1; i < n; i++) {
      leftMax[i] = Math.max(leftMax[i - 1], height[i]);
    }

    // pre-compute the rightMax:
    rightMax[n - 1] = height[n - 1];
    for (int i = n - 2; i >= 0; i--) {
      rightMax[i] = Math.max(rightMax[i + 1], height[i]);
    }

    int res = 0;
    for (int i = 0; i < n; i++) {
      res += Math.min(leftMax[i], rightMax[i]) - height[i];
    }

    return res;
  }

  public static int tapWaterTwoPointers(int[] height) {
    int res = 0;
    int l = 0;
    int r = height.length - 1;

    int leftMax = height[l], rightMax = height[r];
    while (l < r) {
      if (leftMax < rightMax) {
        l++;
        leftMax = Math.max(leftMax, height[l]);
        res += leftMax - height[l];
      } else {
        r--;
        rightMax = Math.max(rightMax, height[r]);
        res += rightMax - height[r];
      }
    }

    return res;
  }

}

/**
 * brute force:
 * ============
 * - for each iteration, find the leftMax & rightMax then apply the logic.
 * - T.C: O(n^2)
 * - S.C: O(1)
 * better approach:
 * ================
 * - pre-compute the leftMax & rightMax for each index,
 * then apply the logic in single iteration to get result.
 * - T.C: O(n)
 * - S.C: O(n)
 * two pointers approach:
 * ======================
 * - we keep track of leftMax & rightMax based on the appearance of bars with max heights
 * using the left & right pointers.
 * T.C: O(n)
 * S.C: O(1)
 */
