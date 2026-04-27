package dp;

import java.util.Arrays;

/**
 * Problem: Ways to Cover Distance
 * Link: https://leetcode.com/problems/climbing-stairs/ (Classic variant 1,2,3 steps)
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class CoverDistance {
    
    public int countWays(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return solve(n, memo);
    }
    
    private int solve(int n, int[] memo) {
        // Exceeded base level target
        if (n < 0) return 0;
        // Perfect step alignment to bottom
        if (n == 0) return 1; 
        
        if (memo[n] != -1) {
            return memo[n];
        }
        
        // Sum of permutations stepping either (1, 2, or 3 down)
        return memo[n] = solve(n - 1, memo) + solve(n - 2, memo) + solve(n - 3, memo);
    }
}
