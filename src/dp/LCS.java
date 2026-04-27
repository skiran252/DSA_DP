package dp;

import java.util.Arrays;

/**
 * Problem: Longest Common Subsequence
 * Link: https://leetcode.com/problems/longest-common-subsequence/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class LCS {

    public int longestCommonSubsequence(String text1, String text2) {
        int[][] memo = new int[text1.length()][text2.length()];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return solve(text1, text2, text1.length() - 1, text2.length() - 1, memo);
    }
    
    private int solve(String s1, String s2, int i, int j, int[][] memo) {
        // Base case: If either string is exhausted, there are no common characters left
        if (i < 0 || j < 0) return 0;
        
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        
        // If characters match, they definitively contribute 1 to the alignment length
        if (s1.charAt(i) == s2.charAt(j)) {
            return memo[i][j] = 1 + solve(s1, s2, i - 1, j - 1, memo);
        }
        
        // If characters don't match, we branch into two permutations:
        // shifting the first sequence index or shifting the second sequence index
        return memo[i][j] = Math.max(solve(s1, s2, i - 1, j, memo), 
                                     solve(s1, s2, i, j - 1, memo));
    }
}
