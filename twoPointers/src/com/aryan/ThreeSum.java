package com.aryan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ThreeSum {
  public static void main(String[] args) {
    int[] nums = new int[]{-1, 0, 1, 2, -1, -4};
    List<List<Integer>> result = threeSumUsingSorting(nums);
    System.out.println(result);
  }

  public static List<List<Integer>> threeSumBruteForce(int[] nums) {
    int n = nums.length;
    List<List<Integer>> ans = new ArrayList<>();

    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        for (int k = j + 1; k < n; k++) {
          List<Integer> output = new ArrayList<>();
          int sum = nums[i] + nums[j] + nums[k];
          if (sum == 0) {
            output.add(nums[i]);
            output.add(nums[j]);
            output.add(nums[k]);
            output.sort(Comparator.comparingInt(a -> a));
            if (!ans.contains(output)) {
              ans.add(output);
            }
          }
        }
      }
    }
    return ans;
  }

  public static List<List<Integer>> threeSumUsingSorting(int[] nums) {
    List<List<Integer>> ans = new ArrayList<>();
    int n = nums.length;
    Arrays.sort(nums);

    for (int i = 0; i <= n - 3; i++) {
      int s = i + 1, e = n - 1;
      int remaining = -nums[i];
      while (s < e) {
        int sum = nums[s] + nums[e];
//        System.out.printf("nums[i]: %d, sum: %d, rem: %d \n", nums[i], sum, remaining);
        if (sum < remaining) s++;
        else if (sum > remaining) e--;
        else {
          List<Integer> output = new ArrayList<>();
          output.add(nums[i]);
          output.add(nums[s]);
          output.add(nums[e]);
          output.sort(Comparator.comparingInt(a -> a));
//          System.out.println(output);
          if (!ans.contains(output)) {
            ans.add(output);
//            System.out.println("after adding ans: " + ans);
          }
          s++;
          e--;
        }
      }
    }

    return ans;
  }

}

/**
 *
 *
 *
 */
