package dp;

import java.util.Arrays;

/**
 * Problem: 0-1 Knapsack
 * Link: https://www.geeksforgeeks.org/problems/0-1-knapsack-problem0945/1
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N * W)
 * Space Complexity: O(N * W)
 */
public class ZeroOneKnapsack {

    public static int knapSack(int W, int wt[], int val[], int n) {
        int[][] memo = new int[n][W + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return solve(W, wt, val, n - 1, memo); // Start tracing natively from last item
    }
    
    private static int solve(int W, int[] wt, int[] val, int i, int[][] memo) {
        // Base Case: No items left or capacity is 0
        if (i < 0 || W == 0) return 0; 
        
        if (memo[i][W] != -1) {
            return memo[i][W];
        }
        
        int take = 0;
        if (wt[i] <= W) { // Can accommodate capacity
            // Index strictly shifts backward to enforce 0-1 picking
            take = val[i] + solve(W - wt[i], wt, val, i - 1, memo);
        }
        int skip = solve(W, wt, val, i - 1, memo);
        
        return memo[i][W] = Math.max(take, skip);
    }
}
