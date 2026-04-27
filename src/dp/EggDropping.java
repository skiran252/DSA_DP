package dp;

import java.util.Arrays;

/**
 * Problem: Egg Dropping Puzzle
 * Link: https://leetcode.com/problems/super-egg-drop/
 * 
 * Description:
 * You are given `n` identical eggs and you have access to a `k`-floored building from 1 to `k`.
 * Find the minimum number of attempts to find the critical floor in the worst case.
 * 
 * Contains two approaches:
 * 1. Classic DP (Intuitive but slower)
 * 2. Optimized DP with Binary Search
 */
public class EggDropping {

    // ========================================================================
    // APPROACH 1: Intuitive Classic DP (O(N * K^2))
    // Highly intuitive for learning. For every floor, we try dropping the egg
    // and take the worst case outcome (it breaks or survives), then we pick
    // the floor that minimizes this worst case.
    // ========================================================================
    public int superEggDropIntuitive(int n, int k) {
        int[][] memo = new int[n + 1][k + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solveIntuitive(n, k, memo);
    }

    private int solveIntuitive(int eggs, int floors, int[][] memo) {
        // Base cases
        if (floors == 0 || floors == 1) return floors;
        if (eggs == 1) return floors;
        
        if (memo[eggs][floors] != -1) {
            return memo[eggs][floors];
        }
        
        int minAttempts = Integer.MAX_VALUE;
        
        // Try dropping from every floor x from 1 to 'floors'
        for (int x = 1; x <= floors; x++) {
            // Egg breaks: we lose an egg, search space is now below floor x (x - 1)
            int broken = solveIntuitive(eggs - 1, x - 1, memo);
            
            // Egg survives: eggs remain same, search space is floors above x (floors - x)
            int survived = solveIntuitive(eggs, floors - x, memo);
            
            // We want worst-case attempts from this floor
            int worstCase = 1 + Math.max(broken, survived);
            
            // Find the floor that MINIMIZES this worst-case scenario
            minAttempts = Math.min(minAttempts, worstCase);
        }
        
        return memo[eggs][floors] = minAttempts;
    }

    // ========================================================================
    // APPROACH 2: Optimized DP with Binary Search (O(N * K log K))
    // Instead of doing a linear scan of floors x from 1 to 'floors', we use 
    // binary search to find the intersection point where broken == survived, 
    // which gives the minimum worst-case.
    // ========================================================================
    public int superEggDrop(int n, int k) {
        int[][] memo = new int[n + 1][k + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solveOptimized(n, k, memo);
    }

    private int solveOptimized(int eggs, int floors, int[][] memo) {
        // Base cases
        if (floors == 0 || floors == 1) return floors;
        if (eggs == 1) return floors;
        
        if (memo[eggs][floors] != -1) {
            return memo[eggs][floors];
        }
        
        int min = Integer.MAX_VALUE;
        int low = 1, high = floors;
        
        // Binary search to find the optimal floor to drop the egg
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            // If egg breaks, we go down: (eggs - 1), (mid - 1) floors left
            int broken = solveOptimized(eggs - 1, mid - 1, memo);
            // If egg survives, we go up: eggs, (floors - mid) floors left
            int survived = solveOptimized(eggs, floors - mid, memo);
            
            // We want worst-case attempts from this floor
            int worstCase = 1 + Math.max(broken, survived);
            
            // Adjust search space
            if (broken < survived) {
                low = mid + 1; // broken < survived, we can afford to drop from a higher floor
            } else {
                high = mid - 1; // broken >= survived, worst case is lower
            }
            
            min = Math.min(min, worstCase);
        }
        
        return memo[eggs][floors] = min;
    }
}
