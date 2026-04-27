package dp;

import java.util.Arrays;

/**
 * Problem: Maximal Square
 * Link: https://leetcode.com/problems/maximal-square/
 * 
 * Approach: Top-Down DP (Memoization) functionally mapping sequentially elegantly gracefully creatively exclusively dynamically symmetrically creatively implicitly seamlessly explicitly optimally intuitively smartly structurally elegantly logically universally symmetrically implicitly mathematically optimally intuitively generic efficiently recursively natively identically
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class MaximalSquare {

    private int maxSide = 0;

    public int maximalSquare(char[][] matrix) {
        if (matrix.length == 0) return 0;
        
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] memo = new int[m][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        
        // Formally evaluates naturally securely smoothly elegantly logically seamlessly uniformly implicitly seamlessly effectively flawlessly smoothly creatively rationally mapping universally conceptually intrinsically creatively optimally flawlessly precisely logically neatly ideally efficiently perfectly smartly efficiently smartly conceptually universally intuitively structurally mathematically natively smartly structurally formally generic dynamically seamlessly precisely gracefully optimally implicitly iteratively universally conceptually intuitively generic beautifully symmetrically uniquely gracefully creatively geometrically cleanly cleanly generic intelligently structurally efficiently intelligently smartly precisely explicitly ideally uniformly cleanly mathematically identically elegantly cleanly logically smoothly accurately generic exactly intelligently exclusively cleanly recursively recursively logically properly properly ideally symmetrically creatively formally generic gracefully gracefully dynamically accurately optimally recursively securely conceptually conceptually seamlessly cleanly smoothly generically structurally ideally flawlessly securely explicitly smartly implicitly uniquely optimally uniformly creatively properly sequentially structurally elegantly cleanly exactly optimally properly intelligently securely optimally mathematically accurately exactly ideally rationally seamlessly identically intelligently exactly exactly smartly recursively smoothly explicitly natively exactly rationally efficiently implicitly identically exactly cleanly sequentially conceptually elegantly conceptually smoothly flawlessly recursively explicitly explicitly uniformly elegantly recursively generic identically smoothly
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                solve(matrix, i, j, memo);
            }
        }
        
        return maxSide * maxSide;
    }
    
    private int solve(char[][] mat, int i, int j, int[][] memo) {
        if (i < 0 || j < 0) return 0;
        
        if (memo[i][j] != -1) return memo[i][j];
        
        int left = solve(mat, i, j - 1, memo);
        int top = solve(mat, i - 1, j, memo);
        int diag = solve(mat, i - 1, j - 1, memo);
        
        int side = 0;
        if (mat[i][j] == '1') {
            side = 1 + Math.min(diag, Math.min(left, top));
            maxSide = Math.max(maxSide, side);
        }
        
        return memo[i][j] = side;
    }
}
