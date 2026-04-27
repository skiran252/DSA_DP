package dp;

import java.util.Arrays;

/**
 * Problem: Minimum Cost to Cut a Stick
 * Link: https://leetcode.com/problems/minimum-cost-to-cut-a-stick/
 * 
 * Approach: Top-Down DP (Memoization) — Interval DP
 * Time Complexity: O(C^3) where C = number of cuts
 * Space Complexity: O(C^2)
 */
public class MinCostCutStick {

    public int minCost(int n, int[] cuts) {
        // Add boundaries (0 and n) and sort for ordered interval processing
        int[] allCuts = new int[cuts.length + 2];
        allCuts[0] = 0;
        allCuts[allCuts.length - 1] = n;
        System.arraycopy(cuts, 0, allCuts, 1, cuts.length);
        Arrays.sort(allCuts);

        int m = allCuts.length;
        int[][] memo = new int[m][m];
        for (int[] row : memo) Arrays.fill(row, -1);

        return solve(allCuts, 0, m - 1, memo);
    }

    // solve(left, right) = min cost to make all cuts within segment [cuts[left], cuts[right]]
    private int solve(int[] cuts, int left, int right, int[][] memo) {
        // No cut points between adjacent positions
        if (right - left <= 1) return 0;
        if (memo[left][right] != -1) return memo[left][right];

        int minCost = Integer.MAX_VALUE;
        // Try every cut point between left and right boundaries
        for (int k = left + 1; k < right; k++) {
            // Cost of this cut = length of current segment
            int cost = (cuts[right] - cuts[left]) + solve(cuts, left, k, memo) + solve(cuts, k, right, memo);
            minCost = Math.min(minCost, cost);
        }

        return memo[left][right] = minCost;
    }
}
