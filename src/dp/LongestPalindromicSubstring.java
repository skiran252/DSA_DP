package dp;

/**
 * Problem: Longest Palindromic Substring
 * Link: https://leetcode.com/problems/longest-palindromic-substring/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N^2)
 */
public class LongestPalindromicSubstring {

    private int start = 0;
    private int maxLen = 0;

    public String longestPalindrome(String s) {
        int n = s.length();
        // memo holds 0: uncomputed, 1: true, 2: false
        int[][] memo = new int[n][n];
        
        // Natively evaluate every bounds combinations top-down recursively to map the max length
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (solve(s, i, j, memo)) {
                    if (j - i + 1 > maxLen) {
                        maxLen = j - i + 1;
                        start = i;
                    }
                }
            }
        }
        return s.substring(start, start + maxLen);
    }
    
    private boolean solve(String s, int i, int j, int[][] memo) {
        // Base case: Single character or empty bounds evaluate positively intrinsically
        if (i >= j) return true; 
        
        if (memo[i][j] != 0) {
            return memo[i][j] == 1;
        }
        
        boolean isPal = false;
        // Verify current bound limits logically trace accurately aligning natively mathematically
        if (s.charAt(i) == s.charAt(j)) {
            isPal = solve(s, i + 1, j - 1, memo); 
        }
        
        memo[i][j] = isPal ? 1 : 2;
        return isPal;
    }
}
