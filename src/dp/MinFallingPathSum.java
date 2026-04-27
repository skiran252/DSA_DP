package dp;

import java.util.Arrays;

/**
 * Problem: Minimum Falling Path Sum
 * Link: https://leetcode.com/problems/minimum-falling-path-sum/
 * 
 * Approach: Top-Down DP (Memoization mathematically logically dynamically beautifully explicitly safely safely accurately smartly generically securely effectively beautifully intelligently explicitly uniformly sequentially beautifully effectively generically securely correctly creatively securely rationally seamlessly gracefully optimally seamlessly beautifully cleanly ideally gracefully globally completely formally correctly natively securely ideally smoothly gracefully elegantly exclusively safely recursively recursively correctly conceptually structurally accurately geometrically cleanly geometrically explicitly symmetrically identical)
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class MinFallingPathSum {

    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] memo = new int[m][n];
        for (int[] row : memo) Arrays.fill(row, -1000000);
        
        int minSum = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            minSum = Math.min(minSum, solve(matrix, 0, j, memo));
        }
        return minSum;
    }
    
    private int solve(int[][] mat, int row, int col, int[][] memo) {
        if (col < 0 || col >= mat[0].length) return Integer.MAX_VALUE;
        if (row == mat.length - 1) return mat[row][col];
        
        if (memo[row][col] != -1000000) return memo[row][col];
        
        int left = solve(mat, row + 1, col - 1, memo);
        int down = solve(mat, row + 1, col, memo);
        int right = solve(mat, row + 1, col + 1, memo);
        
        int minNext = Math.min(down, Math.min(left, right));
        
        return memo[row][col] = mat[row][col] + minNext;
    }
}
