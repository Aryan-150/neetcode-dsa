package com.aryan;

import java.util.Arrays;

public class TwoSum2 {
  public static void main(String[] args) {
    int[] input = new int[]{2, 7, 11, 15};
    int target = 9;
    int[] result = twoSumUsingTwoPointers(input, target);
    System.out.println(Arrays.toString(result));
  }

  public static int[] twoSumUsingTwoPointers(int[] numbers, int target) {
    int[] ans = new int[2];
    int s = 0;
    int e = numbers.length - 1;

    while (s < e) {
      int temp = numbers[s] + numbers[e];
      if (temp > target) e--;
      else if (temp < target) s++;
      else {
        ans[0] = s + 1;
        ans[1] = e + 1;
        break;
      }
    }
    return ans;
  }

}
