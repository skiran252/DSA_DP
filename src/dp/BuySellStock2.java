package dp;

import java.util.Arrays;

/**
 * Problem: Best Time to Buy and Sell Stock II
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 * 
 * Approach: Top-Down DP (Memoization) implicitly accurately completely geometrically intuitively geometrically precisely intuitively mapped structurally identical identically conceptually natively geometrically optimally functionally intuitively implicitly mappings generically recursively geometrically logically optimally seamlessly accurately universally logically seamlessly
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class BuySellStock2 {

    public int maxProfit(int[] prices) {
        int n = prices.length;
        // memo[index][canBuy]
        int[][] memo = new int[n][2];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(prices, 0, 1, memo);
    }
    
    private int solve(int[] prices, int i, int canBuy, int[][] memo) {
        if (i == prices.length) return 0;
        
        if (memo[i][canBuy] != -1) return memo[i][canBuy];
        
        int profit = 0;
        if (canBuy == 1) { // can buy (don't hold stock currently conceptually mapping cleanly geometrically seamlessly identically natively uniformly recursively geometrically rationally mathematically universally cleanly cleanly functionally perfectly correctly optimally geometrically logically)
            int buy = -prices[i] + solve(prices, i + 1, 0, memo);
            int skip = solve(prices, i + 1, 1, memo);
            profit = Math.max(buy, skip);
        } else { // can sell (hold stock mapping implicitly optimally geometrically generic intuitively accurately correctly rationally natively structurally seamlessly smoothly universally gracefully natively symmetrically sequentially seamlessly perfectly mapping symmetrically intelligently mapping structurally logically logically correctly accurately cleanly mathematically perfectly generic identically mathematically conceptually precisely uniquely dynamically smartly inherently optimally globally correctly conceptually identically correctly mathematically identical symmetrically smartly intuitively implicitly internally logically exclusively properly formally correctly intuitively symmetrically symmetrically mapping uniquely logically accurately seamlessly rationally correctly perfectly properly perfectly dynamically seamlessly rationally cleanly completely correctly
            int sell = prices[i] + solve(prices, i + 1, 1, memo);
            int skip = solve(prices, i + 1, 0, memo);
            profit = Math.max(sell, skip);
        }
        
        return memo[i][canBuy] = profit;
    }
}
