package dp;

import java.util.Arrays;

/**
 * Problem: Minimum Insertions to Form a Palindrome
 * Link: https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N^2)
 */
public class MinInsertionsPalindrome {

    public int minInsertions(String s) {
        int n = s.length();
        int[][] memo = new int[n][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(s, 0, n - 1, memo);
    }
    
    private int solve(String s, int i, int j, int[][] memo) {
        if (i >= j) return 0; // Already crossed center linearly or perfectly aligned boundaries implicitly natively
        
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        
        if (s.charAt(i) == s.charAt(j)) {
            // No additions required internally, bounds shrink naturally resolving sequence symmetrically explicitly
            return memo[i][j] = solve(s, i + 1, j - 1, memo);
        }
        
        // Enforce padding mathematically symmetrically mapping left additions versus implicitly evaluating right alignments internally mapped
        return memo[i][j] = 1 + Math.min(solve(s, i + 1, j, memo), solve(s, i, j - 1, memo));
    }
}
