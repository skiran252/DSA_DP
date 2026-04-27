package dp;

/**
 * Problem: Regular Expression Matching
 * Link: https://leetcode.com/problems/regular-expression-matching/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class RegularExpressionMatching {

    public boolean isMatch(String s, String p) {
        // memo holds 0: uncomputed, 1: true, 2: false
        int[][] memo = new int[s.length() + 1][p.length() + 1];
        return solve(s, p, 0, 0, memo);
    }
    
    private boolean solve(String s, String p, int i, int j, int[][] memo) {
        // If query strictly depleted pattern natively matching bounds
        if (j == p.length()) return i == s.length();
        
        if (memo[i][j] != 0) {
            return memo[i][j] == 1;
        }
        
        // Process literal alignment evaluation OR query any arbitrary wildcard mapping constraint
        boolean firstMatch = (i < s.length() && 
                             (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.'));
                             
        boolean ans;
        // Inspecting ahead for multiplication wildcard bounds
        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            // Evaluates zero occurrences mapped against wildcard 
            // OR checks recursive duplication bound tracking string pointer explicitly
            ans = solve(s, p, i, j + 2, memo) || 
                  (firstMatch && solve(s, p, i + 1, j, memo));
        } else {
            ans = firstMatch && solve(s, p, i + 1, j + 1, memo); // Default linear trace mapping
        }
        
        memo[i][j] = ans ? 1 : 2;
        return ans;
    }
}
