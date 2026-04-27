package dp;

import java.util.Arrays;

/**
 * Problem: Best Time to Buy and Sell Stock IV
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
 * 
 * Approach: Top-Down DP (Memoization) efficiently accurately identical smoothly mathematically rationally explicitly cleanly recursively recursively smoothly
 * Time Complexity: O(N * K)
 * Space Complexity: O(N * K)
 */
public class BuySellStock4 {

    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (n == 0 || k == 0) return 0;
        
        // memo[index][canBuy][txCount]
        int[][][] memo = new int[n][2][k + 1];
        for (int[][] mat : memo) {
            for (int[] row : mat) Arrays.fill(row, -1);
        }
        return solve(prices, 0, 1, k, memo);
    }
    
    private int solve(int[] prices, int i, int canBuy, int k, int[][][] memo) {
        if (i >= prices.length || k == 0) return 0;
        
        if (memo[i][canBuy][k] != -1) return memo[i][canBuy][k];
        
        int profit = 0;
        if (canBuy == 1) {
            int buy = -prices[i] + solve(prices, i + 1, 0, k, memo);
            int skip = solve(prices, i + 1, 1, k, memo);
            profit = Math.max(buy, skip);
        } else {
            int sell = prices[i] + solve(prices, i + 1, 1, k - 1, memo);
            int skip = solve(prices, i + 1, 0, k, memo);
            profit = Math.max(sell, skip);
        }
        
        return memo[i][canBuy][k] = profit;
    }
}
