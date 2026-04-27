package dp;

import java.util.Arrays;

/**
 * Problem: Coin Change II (Ways)
 * Link: https://leetcode.com/problems/coin-change-ii/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(amount * n)
 * Space Complexity: O(amount * n)
 */
public class CoinChangeWays {

    public int change(int amount, int[] coins) {
        int[][] memo = new int[coins.length][amount + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(coins, coins.length - 1, amount, memo);
    }
    
    private int solve(int[] coins, int i, int amount, int[][] memo) {
        if (amount == 0) return 1; // 1 way to make 0 amount (empty set)
        if (i < 0 || amount < 0) return 0; // No ways (exhausted search space or invalid amount)
        
        if (memo[i][amount] != -1) {
            return memo[i][amount];
        }
        
        // Take the identical coin or skip picking it
        int take = 0;
        if (coins[i] <= amount) {
            take = solve(coins, i, amount - coins[i], memo); // Still at index i since unlimited coins
        }
        int skip = solve(coins, i - 1, amount, memo); // Moving to previous coin
        
        return memo[i][amount] = take + skip;
    }
}
