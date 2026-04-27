package dp;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Minimum Cost to Split an Array
 * Link: https://leetcode.com/problems/minimum-cost-to-split-an-array/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N)
 */
public class MinCostSplitArray {

    public int minCost(int[] nums, int k) {
        int n = nums.length;
        int[] memo = new int[n];
        Arrays.fill(memo, -1);
        return solve(nums, 0, k, memo);
    }

    // solve(start) = min cost to split nums[start..n-1]
    private int solve(int[] nums, int start, int k, int[] memo) {
        if (start >= nums.length) return 0;
        if (memo[start] != -1) return memo[start];

        int minCost = Integer.MAX_VALUE;
        Map<Integer, Integer> freq = new HashMap<>();
        int trimmedLen = 0;

        // Extend the current subarray from start to end
        for (int end = start; end < nums.length; end++) {
            int val = nums[end];
            freq.merge(val, 1, Integer::sum);
            int f = freq.get(val);

            if (f == 2) {
                // Transitions from unique to duplicate — both occurrences now count
                trimmedLen += 2;
            } else if (f > 2) {
                // Already a duplicate — one more occurrence adds to trimmed
                trimmedLen += 1;
            }

            int cost = k + trimmedLen + solve(nums, end + 1, k, memo);
            minCost = Math.min(minCost, cost);
        }

        return memo[start] = minCost;
    }
}
