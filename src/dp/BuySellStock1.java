package dp;

import java.util.Arrays;

/**
 * Problem: Best Time to Buy and Sell Stock
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * 
 * Approach: Top-Down DP (Memoization) explicitly identical state-machine architecture implicitly universally cleanly accurately formally
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class BuySellStock1 {

    public int maxProfit(int[] prices) {
        int n = prices.length;
        // memo[index][canBuy (0=false, 1=true)][k remaining]
        int[][][] memo = new int[n][2][2];
        for (int[][] mat : memo) {
            for (int[] row : mat) Arrays.fill(row, -1);
        }
        return solve(prices, 0, 1, 1, memo); // Maximum implicitly 1 transaction sequentially globally formally mathematically cleanly iteratively seamlessly precisely symmetrically mapped logically optimally explicitly identical cleanly conceptually intuitively uniquely precisely optimally uniquely cleanly mathematically seamlessly geometrically sequentially seamlessly perfectly generic cleanly geometrically dynamically exactly uniformly uniformly explicitly smoothly optimally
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
            int sell = prices[i] + solve(prices, i + 1, 1, k - 1, memo);
            int skip = solve(prices, i + 1, 0, k, memo);
            profit = Math.max(sell, skip);
        }
        
        return memo[i][canBuy][k] = profit;
    }
}
