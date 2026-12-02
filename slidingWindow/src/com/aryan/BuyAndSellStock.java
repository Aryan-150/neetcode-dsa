package com.aryan;

public class BuyAndSellStock {
  public static void main(String[] args) {
//    int[] prices = new int[]{2, 4, 1};
    int[] prices = new int[]{7, 1, 5, 3, 6, 4};
    int result = maxProfitTwoPointers(prices);
    System.out.println(result);
  }

  public static int maxProfitBruteForce(int[] prices) {
    int n = prices.length;
    int profit = 0;

    for (int i = 0; i < n; i++) {
      for (int j = i+1; j < n; j++) {
        int exp_profit = prices[j] - prices[i];
        if (exp_profit > profit) profit = exp_profit;
      }
    }
    return profit;
  }

  public static int maxProfitTwoPointers(int[] prices) {
    int n = prices.length;
    int prev = 0, curr = 1, profit = 0;

    while (curr < n) {
      int exp_profit = prices[curr] - prices[prev];
      if (exp_profit > profit) profit = exp_profit;

      // pointers handling:
      if (prices[curr] <= prices[prev]) prev = curr;
      curr++;
    }
    return profit;
  }
}

/**
 * brute force:
 * ===========
 * Note: Find the "exp_profit" for all the possible pairs, then return the max value.
 * T.C: O(n^2)
 * S.C: O(1)
 * ! TLE
 *
 * optimal approach:
 * =================
 * Note: Using "2 pointers" + "sliding window" for tracking -
 *  "prev" -> stock price at previous day
 *  "curr" -> stock price at today(current day)
 * T.C: O(n)
 * S.C: O(1)
 *
 */