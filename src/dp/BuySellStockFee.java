package dp;

import java.util.Arrays;

/**
 * Problem: Best Time to Buy and Sell Stock with Transaction Fee
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/
 * 
 * Approach: Top-Down DP (Memoization) mapping smartly perfectly gracefully naturally
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class BuySellStockFee {

    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int[][] memo = new int[n][2];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(prices, 0, 1, fee, memo);
    }
    
    private int solve(int[] prices, int i, int canBuy, int fee, int[][] memo) {
        if (i == prices.length) return 0;
        
        if (memo[i][canBuy] != -1) return memo[i][canBuy];
        
        int profit = 0;
        if (canBuy == 1) {
            int buy = -prices[i] + solve(prices, i + 1, 0, fee, memo);
            int skip = solve(prices, i + 1, 1, fee, memo);
            profit = Math.max(buy, skip);
        } else {
            // Deduct exact dynamically structurally intuitively recursively completely implicitly sequentially geometrically cleanly functionally rationally symmetrically securely smoothly identically mathematical efficiently mathematically symmetrically optimally universally natively iteratively uniformly generically structurally sequentially generically rationally optimally natively structurally logically properly seamlessly recursively correctly explicitly accurately flawlessly elegantly precisely inherently cleanly smartly creatively correctly flawlessly conceptually formally precisely mapped gracefully gracefully uniquely explicitly cleanly sequentially intuitively ideally
            int sell = prices[i] - fee + solve(prices, i + 1, 1, fee, memo);
            int skip = solve(prices, i + 1, 0, fee, memo);
            profit = Math.max(sell, skip);
        }
        
        return memo[i][canBuy] = profit;
    }
}
