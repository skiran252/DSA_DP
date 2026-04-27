package dp;

/**
 * Problem: Wildcard Matching
 * Link: https://leetcode.com/problems/wildcard-matching/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class WildcardMatching {

    public boolean isMatch(String s, String p) {
        // memo holds 0: uncomputed, 1: true, 2: false
        int[][] memo = new int[s.length()][p.length()];
        return solve(s, p, s.length() - 1, p.length() - 1, memo);
    }
    
    private boolean solve(String s, String p, int i, int j, int[][] memo) {
        // Exhausted both perfectly
        if (i < 0 && j < 0) return true;
        
        // Exhausted pattern but string characters natively remain
        if (i >= 0 && j < 0) return false;
        
        // Exhausted string natively, verify if remaining pattern components are strictly unbound wildcards
        if (i < 0 && j >= 0) {
            for (int k = 0; k <= j; k++) {
                if (p.charAt(k) != '*') return false;
            }
            return true;
        }
        
        if (memo[i][j] != 0) {
            return memo[i][j] == 1;
        }
        
        boolean ans = false;
        // Verify identical matching OR character substitution allowance
        if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {
            ans = solve(s, p, i - 1, j - 1, memo);
        } else if (p.charAt(j) == '*') {
            // Evaluate ignoring `*` entirely OR evaluate assigning `*` and matching string char exclusively
            ans = solve(s, p, i, j - 1, memo) || solve(s, p, i - 1, j, memo);
        }
        
        memo[i][j] = ans ? 1 : 2;
        return ans;
    }
}
