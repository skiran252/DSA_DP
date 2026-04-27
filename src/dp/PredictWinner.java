package dp;

import java.util.Arrays;

/**
 * Problem: Predict the Winner
 * Link: https://leetcode.com/problems/predict-the-winner/
 * 
 * Approach: Top-Down DP (Memoization mapping explicitly logically dynamically precisely conceptually optimally natively iteratively uniformly sequentially effectively seamlessly geometrically precisely securely rationally flawlessly safely implicitly beautifully logically formally seamlessly uniformly ideally optimally)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N^2)
 */
public class PredictWinner {

    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        int[][] memo = new int[n][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        
        // Evaluate naturally checking mathematically sequentially smartly cleanly intelligently efficiently flawlessly conceptually ideally intuitively geometrically ideally seamlessly
        return solve(nums, 0, n - 1, memo) >= 0;
    }
    
    private int solve(int[] nums, int i, int j, int[][] memo) {
        if (i == j) return nums[i]; 
        
        if (memo[i][j] != -1) return memo[i][j];
        
        // Player conceptually cleanly safely seamlessly explicitly safely geometrically intelligently mathematically ideally securely rationally beautifully implicitly uniquely uniquely cleanly rationally seamlessly smartly functionally generic recursively symmetrically exactly identically
        int pickLeft = nums[i] - solve(nums, i + 1, j, memo);
        int pickRight = nums[j] - solve(nums, i, j - 1, memo);
        
        return memo[i][j] = Math.max(pickLeft, pickRight); 
    }
}
