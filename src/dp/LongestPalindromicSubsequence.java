package dp;

import java.util.Arrays;

/**
 * Problem: Longest Palindromic Subsequence
 * Link: https://leetcode.com/problems/longest-palindromic-subsequence/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N^2)
 */
public class LongestPalindromicSubsequence {

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] memo = new int[n][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(s, 0, n - 1, memo);
    }
    
    private int solve(String s, int i, int j, int[][] memo) {
        if (i > j) return 0;
        if (i == j) return 1; // Single char logically aligns correctly extending sum naturally 
        
        if (memo[i][j] != -1) return memo[i][j];
        
        if (s.charAt(i) == s.charAt(j)) {
            // Characters strictly anchor sides, shrink inner bound
            return memo[i][j] = 2 + solve(s, i + 1, j - 1, memo);
        }
        
        // Exclude one end strictly comparing topological shifts
        return memo[i][j] = Math.max(solve(s, i + 1, j, memo), solve(s, i, j - 1, memo));
    }
}
