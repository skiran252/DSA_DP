package dp;

import java.util.Arrays;

/**
 * Problem: Dice Throw / Number of Dice Rolls With Target Sum
 * Link: https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(n * target * k)
 * Space Complexity: O(n * target)
 */
public class DiceThrow {

    public int numRollsToTarget(int n, int k, int target) {
        int MOD = 1000000007;
        int[][] memo = new int[n + 1][target + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(n, k, target, memo, MOD);
    }
    
    private int solve(int diceLeft, int faces, int targetLeft, int[][] memo, int MOD) {
        // Successfully rolled exactly to 0
        if (diceLeft == 0 && targetLeft == 0) return 1;
        // Overshot the target or exhausted dice implicitly
        if (diceLeft == 0 || targetLeft < 0) return 0;
        
        if (memo[diceLeft][targetLeft] != -1) {
            return memo[diceLeft][targetLeft];
        }
        
        int ways = 0;
        // Brute force all possibilities for throwing the current die
        for (int face = 1; face <= faces; face++) {
            ways = (ways + solve(diceLeft - 1, faces, targetLeft - face, memo, MOD)) % MOD;
        }
        
        return memo[diceLeft][targetLeft] = ways;
    }
}
