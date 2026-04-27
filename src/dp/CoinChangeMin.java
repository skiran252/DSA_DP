package dp;

import java.util.Arrays;

/**
 * Problem: Coin Change (Min Coins)
 * Link: https://leetcode.com/problems/coin-change/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(amount * n)
 * Space Complexity: O(amount)
 */
public class CoinChangeMin {

    public int coinChange(int[] coins, int amount) {
        int[] memo = new int[amount + 1];
        Arrays.fill(memo, -1);
        int result = solve(coins, amount, memo);
        return result == Integer.MAX_VALUE ? -1 : result;
    }
    
    private int solve(int[] coins, int amount, int[] memo) {
        if (amount == 0) return 0; // 0 coins needed for 0 amount
        if (amount < 0) return Integer.MAX_VALUE; // invalid coin combination
        
        if (memo[amount] != -1) {
            return memo[amount];
        }
        
        int minCoins = Integer.MAX_VALUE;
        for (int coin : coins) {
            int res = solve(coins, amount - coin, memo);
            // If combination is valid, take it as candidate
            if (res != Integer.MAX_VALUE) {
                minCoins = Math.min(minCoins, 1 + res);
            }
        }
        
        return memo[amount] = minCoins;
    }
}
