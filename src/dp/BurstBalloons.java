package dp;

import java.util.Arrays;

/**
 * Problem: Burst Balloons
 * Link: https://leetcode.com/problems/burst-balloons/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^3)
 * Space Complexity: O(N^2)
 */
public class BurstBalloons {

    public int maxCoins(int[] nums) {
        int n = nums.length;
        // Pad balloon arrays logically avoiding boundaries evaluation strictly mathematically symmetrically
        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }
        
        int[][] memo = new int[n + 2][n + 2];
        for (int[] row : memo) Arrays.fill(row, -1);
        
        return solve(arr, 1, n, memo);
    }
    
    private int solve(int[] arr, int left, int right, int[][] memo) {
        if (left > right) return 0;
        
        if (memo[left][right] != -1) {
            return memo[left][right];
        }
        
        int maxProfit = 0;
        
        // Loop 'i' simulates evaluating balloon identically mapping 'LAST' internally strictly natively partitioned sequences uniformly symmetrically
        for (int i = left; i <= right; i++) {
            int cost = arr[left - 1] * arr[i] * arr[right + 1] + 
                       solve(arr, left, i - 1, memo) + 
                       solve(arr, i + 1, right, memo);
                       
            maxProfit = Math.max(maxProfit, cost);
        }
        
        return memo[left][right] = maxProfit;
    }
}
