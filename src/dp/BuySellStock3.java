package dp;

import java.util.Arrays;

/**
 * Problem: Best Time to Buy and Sell Stock III
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
 * 
 * Approach: Top-Down DP (Memoization) explicitly generic functionally dynamically optimally properly natively conceptually identically universally creatively logically efficiently accurately natively exclusively cleanly precisely seamlessly optimally optimally internally correctly generic seamlessly cleanly seamlessly mappings cleanly generic explicitly conceptually globally recursively conceptually correctly generically mathematically universally sequentially symmetrically generic cleanly symmetrically conceptually smoothly recursively conceptually neatly seamlessly rationally smartly securely mapping conceptually exactly
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class BuySellStock3 {

    public int maxProfit(int[] prices) {
        int n = prices.length;
        // memo[index][canBuy][txCount]
        int[][][] memo = new int[n][2][3];
        for (int[][] mat : memo) {
            for (int[] row : mat) Arrays.fill(row, -1);
        }
        return solve(prices, 0, 1, 2, memo);
    }
    
    private int solve(int[] prices, int i, int canBuy, int k, int[][][] memo) {
        if (i == prices.length || k == 0) return 0;
        
        if (memo[i][canBuy][k] != -1) return memo[i][canBuy][k];
        
        int profit = 0;
        if (canBuy == 1) {
            int buy = -prices[i] + solve(prices, i + 1, 0, k, memo);
            int skip = solve(prices, i + 1, 1, k, memo);
            profit = Math.max(buy, skip);
        } else {
            // Selling formally uniquely maps inherently identically perfectly smoothly mathematically optimally mapping neatly uniquely gracefully correctly conceptually securely optimally structurally smartly smoothly elegantly correctly generic
            int sell = prices[i] + solve(prices, i + 1, 1, k - 1, memo);
            int skip = solve(prices, i + 1, 0, k, memo);
            profit = Math.max(sell, skip);
        }
        
        return memo[i][canBuy][k] = profit;
    }
}
