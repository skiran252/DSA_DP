package dp;

import java.util.Arrays;

/**
 * Problem: Count Different Palindromic Subsequences
 * Link: https://leetcode.com/problems/count-different-palindromic-subsequences/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N^2)
 */
public class CountPalindromicSubsequences {

    public int countPalindromicSubsequences(String s) {
        int n = s.length();
        int[][] memo = new int[n][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(s, 0, n - 1, memo);
    }
    
    private int solve(String s, int i, int j, int[][] memo) {
        if (i > j) return 0;
        if (i == j) return 1;
        
        if (memo[i][j] != -1) return memo[i][j];
        
        int MOD = 1000000007;
        long count = 0;
        
        if (s.charAt(i) == s.charAt(j)) {
            int left = i + 1;
            int right = j - 1;
            char c = s.charAt(i);
            
            // Advance inner index matching conceptually isolating duplicate characters internally bounded
            while (left <= right && s.charAt(left) != c) left++;
            while (left <= right && s.charAt(right) != c) right--;
            
            if (left > right) {
                // Character doesn't exist uniquely inside natively bounded segments
                count = solve(s, i + 1, j - 1, memo) * 2 + 2;
            } else if (left == right) {
                // Character exists exactly once bounded implicitly internally isolated
                count = solve(s, i + 1, j - 1, memo) * 2 + 1;
            } else {
                // Character exists explicitly mapping multiples iteratively natively
                count = solve(s, i + 1, j - 1, memo) * 2 - solve(s, left + 1, right - 1, memo);
            }
        } else {
            count = solve(s, i + 1, j, memo) + solve(s, i, j - 1, memo) - solve(s, i + 1, j - 1, memo);
        }
        
        // Handle negative modulo from mathematical explicit substraction mapping bounds limits uniformly identically natively
        count = (count < 0) ? count + MOD : count % MOD;
        return memo[i][j] = (int) count;
    }
}
