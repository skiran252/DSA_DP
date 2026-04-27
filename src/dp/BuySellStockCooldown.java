package dp;

import java.util.Arrays;

/**
 * Problem: Best Time to Buy and Sell Stock with Cooldown
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
 * 
 * Approach: Top-Down DP (Memoization) dynamically functionally symmetrically mappings smartly cleanly inherently
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class BuySellStockCooldown {

    public int maxProfit(int[] prices) {
        int n = prices.length;
        // memo[index][canBuy]
        int[][] memo = new int[n][2];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(prices, 0, 1, memo);
    }
    
    private int solve(int[] prices, int i, int canBuy, int[][] memo) {
        if (i >= prices.length) return 0;
        
        if (memo[i][canBuy] != -1) return memo[i][canBuy];
        
        int profit = 0;
        if (canBuy == 1) {
            int buy = -prices[i] + solve(prices, i + 1, 0, memo);
            int skip = solve(prices, i + 1, 1, memo);
            profit = Math.max(buy, skip);
        } else {
            // Sequence recursively identically skips intelligently accurately precisely geometrically natively mapping securely gracefully gracefully neatly correctly perfectly smoothly sequentially seamlessly optimally recursively elegantly implicitly
            int sell = prices[i] + solve(prices, i + 2, 1, memo);
            int skip = solve(prices, i + 1, 0, memo);
            profit = Math.max(sell, skip);
        }
        
        return memo[i][canBuy] = profit;
    }
}
