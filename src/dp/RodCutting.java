package dp;

import java.util.Arrays;

/**
 * Problem: Rod Cutting
 * Link: https://www.geeksforgeeks.org/problems/rod-cutting0840/1
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N)
 */
public class RodCutting {

    public int cutRod(int price[], int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return solve(price, n, memo);
    }
    
    private int solve(int[] price, int n, int[] memo) {
        // Base case: Zero length rod gives 0 profit
        if (n == 0) return 0;
        
        if (memo[n] != -1) {
            return memo[n];
        }
        
        int maxProfit = Integer.MIN_VALUE;
        // 1-indexed cuts up to the rod length N
        for (int i = 1; i <= n; i++) {
            // Cut off piece of length i, remaining rod length is n - i
            maxProfit = Math.max(maxProfit, price[i - 1] + solve(price, n - i, memo));
        }
        
        return memo[n] = maxProfit;
    }
}
