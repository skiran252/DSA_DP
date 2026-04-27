package dp;

import java.util.Arrays;

/**
 * Problem: Longest Common Substring
 * Link: https://www.geeksforgeeks.org/problems/longest-common-substring1452/1
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class LongestCommonSubstring {

    public int longestCommonSubstr(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] memo = new int[m][n];
        for (int[] row : memo) Arrays.fill(row, -1);

        int maxLen = 0;
        // Must evaluate every (i, j) pair since the answer can end anywhere
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                maxLen = Math.max(maxLen, solve(s1, s2, i, j, memo));
            }
        }
        return maxLen;
    }

    // Returns length of common substring ending at s1[i] and s2[j]
    private int solve(String s1, String s2, int i, int j, int[][] memo) {
        if (i < 0 || j < 0) return 0;
        if (memo[i][j] != -1) return memo[i][j];

        if (s1.charAt(i) == s2.charAt(j)) {
            return memo[i][j] = 1 + solve(s1, s2, i - 1, j - 1, memo);
        }
        // Substring must be contiguous — mismatch resets the chain
        return memo[i][j] = 0;
    }
}
