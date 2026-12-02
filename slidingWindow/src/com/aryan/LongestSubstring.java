package com.aryan;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubstring {
  public static void main(String[] args) {
    String s = "pwwkew";
    int result = lengthOfLongestSubstringOptimal(s);
    System.out.println(result);
  }

  public static int lengthOfLongestSubstringBruteForceHashMap(String s) {
    int n = s.length();
    StringBuilder res = new StringBuilder();

    for (int i = 0; i < n; i++) {
      Map<Character, Integer> mpp = new HashMap<>();
      StringBuilder str = new StringBuilder();
      for (int j = i; j < n; j++) {
        mpp.putIfAbsent(s.charAt(j), 0);
        mpp.put(s.charAt(j), mpp.get(s.charAt(j)) + 1);
        if (mpp.get(s.charAt(j)) >= 2) break;
        str.append(s.charAt(j));
      }
      System.out.println("str: " + str);
      if (str.length() > res.length()) res = str;
      System.out.println("res: " + res);
    }

    return res.length();
  }

  public static int lengthOfLongestSubstringBruteForceHasSet(String s) {
    int n = s.length();
    int maxL = 0;

    for (int i = 0; i < n; i++) {
      Set<Character> unique = new HashSet<>();
      for (int j = i; j < n; j++) {
        char ch = s.charAt(j);
        if (unique.contains(ch)) break;
        unique.add(ch);
      }
      maxL = Math.max(maxL, unique.size());
    }
    return maxL;
  }

  public static int lengthOfLongestSubstringOptimal(String s) {
    int n = s.length();
    int prev = 0, maxL = 0;
    Set<Character> unique = new HashSet<>();

    for (int curr = prev; curr < n; curr++) {
      char ch = s.charAt(curr);
      while (unique.contains(ch)) {
        unique.remove(s.charAt(prev));
        prev++;
      }
      unique.add(ch);
      maxL = Math.max(maxL, curr - prev + 1);
    }
    return maxL;
  }

}

/**
 * brute force:
 * ============
 * Note: using "HasSet" is more optimal than "HashMap".
 * T.C: O(n^2)
 * S.C: O(n)
 * <p>
 * optimal approach:
 * ================
 * Note: using "two pointers" + "sliding window" concepts.
 * T.C: O(n)
 * S.C: O(n)
 *
 */