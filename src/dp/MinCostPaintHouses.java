package dp;

import java.util.Arrays;

/**
 * Problem: Paint House (Minimum Cost to Paint Houses)
 * Link: https://leetcode.com/problems/paint-house/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N * 3) = O(N)
 * Space Complexity: O(N * 3) = O(N)
 */
public class MinCostPaintHouses {

    public int minCost(int[][] costs) {
        int n = costs.length;
        int[][] memo = new int[n][3];
        for (int[] row : memo) Arrays.fill(row, -1);

        // Try each color for the first house
        return Math.min(solve(costs, 0, 0, memo),
               Math.min(solve(costs, 0, 1, memo),
                        solve(costs, 0, 2, memo)));
    }

    // solve(i, c) = min cost to paint houses i..n-1 where house i uses color c
    private int solve(int[][] costs, int i, int color, int[][] memo) {
        if (i == costs.length) return 0;
        if (memo[i][color] != -1) return memo[i][color];

        int cost = costs[i][color];
        int minNext = Integer.MAX_VALUE;
        // Adjacent house must use a different color
        for (int nextColor = 0; nextColor < 3; nextColor++) {
            if (nextColor != color) {
                minNext = Math.min(minNext, solve(costs, i + 1, nextColor, memo));
            }
        }

        return memo[i][color] = cost + minNext;
    }
}
