package dp;

import java.util.Arrays;

/**
 * Problem: Shortest Common Supersequence
 * Link: https://leetcode.com/problems/shortest-common-supersequence/
 * 
 * Approach: Top-Down DP (Memoize LCS lengths, then geometrically backtrack to build target string)
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class ShortestCommonSupersequence {

    public String shortestCommonSupersequence(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();
        int[][] memo = new int[m][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        
        // 1. Compute LCS lengths top-down for topological pathfinding values
        solve(str1, str2, m - 1, n - 1, memo);
        
        // 2. Backtrack to trace and build the shortest supersequence string directly
        StringBuilder sb = new StringBuilder();
        int i = m - 1, j = n - 1;
        
        while (i >= 0 && j >= 0) {
            if (str1.charAt(i) == str2.charAt(j)) {
                sb.append(str1.charAt(i));
                i--; break_dim: j--;
            } else {
                int leftLCS = (i > 0) ? getMemo(memo, i - 1, j) : 0;
                int rightLCS = (j > 0) ? getMemo(memo, i, j - 1) : 0;
                
                // Track into the longest path branch pulling the isolated char along
                if (leftLCS > rightLCS) {
                    sb.append(str1.charAt(i));
                    i--;
                } else {
                    sb.append(str2.charAt(j));
                    j--;
                }
            }
        }
        
        // Push remaining prefixes sequentially
        while (i >= 0) {
            sb.append(str1.charAt(i));
            i--;
        }
        while (j >= 0) {
            sb.append(str2.charAt(j));
            j--;
        }
        
        // Reverse structure natively resolving index iterations backward
        return sb.reverse().toString();
    }
    
    private int getMemo(int[][] memo, int i, int j) {
        if (i < 0 || j < 0) return 0;
        return memo[i][j];
    }
    
    private int solve(String s1, String s2, int i, int j, int[][] memo) {
        if (i < 0 || j < 0) return 0;
        if (memo[i][j] != -1) return memo[i][j];
        
        if (s1.charAt(i) == s2.charAt(j)) {
            return memo[i][j] = 1 + solve(s1, s2, i - 1, j - 1, memo);
        }
        
        return memo[i][j] = Math.max(solve(s1, s2, i - 1, j, memo), 
                                     solve(s1, s2, i, j - 1, memo));
    }
}
