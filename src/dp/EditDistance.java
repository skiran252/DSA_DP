package dp;

import java.util.Arrays;

/**
 * Problem: Edit Distance
 * Link: https://leetcode.com/problems/edit-distance/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class EditDistance {

    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] memo = new int[m][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        
        return solve(word1, word2, m - 1, n - 1, memo);
    }
    
    private int solve(String w1, String w2, int i, int j, int[][] memo) {
        // Base case: Exhausted string 1, must implicitly insert remaining j+1 chars of string 2
        if (i < 0) return j + 1; 
        
        // Base case: Exhausted string 2, must explicitly delete remaining i+1 chars of string 1
        if (j < 0) return i + 1; 
        
        if (memo[i][j] != -1) return memo[i][j];
        
        if (w1.charAt(i) == w2.charAt(j)) {
            // Characters align perfectly, ignore characters and shrink bounds naturally
            return memo[i][j] = solve(w1, w2, i - 1, j - 1, memo);
        }
        
        // Min string transformations simulated topologically:
        int insert = solve(w1, w2, i, j - 1, memo);
        int delete = solve(w1, w2, i - 1, j, memo);
        int replace = solve(w1, w2, i - 1, j - 1, memo);
        
        return memo[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
    }
}
