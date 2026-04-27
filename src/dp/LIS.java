package dp;

import java.util.Arrays;

/**
 * Problem: Longest Increasing Subsequence
 * Link: https://leetcode.com/problems/longest-increasing-subsequence/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N^2)
 */
public class LIS {

    public int lengthOfLIS(int[] nums) {
        // memo[index][prevIndex + 1] -> Note we use + 1 so we can represent prevIndex = -1 as index 0 purely mathematically
        int[][] memo = new int[nums.length][nums.length + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        
        // Starting at index 0 with no previous number selected
        return solve(nums, 0, -1, memo);
    }
    
    private int solve(int[] nums, int i, int prevIndex, int[][] memo) {
        // Base case: Scanned through entire array
        if (i == nums.length) return 0;
        
        // Return if state is already computed
        if (memo[i][prevIndex + 1] != -1) {
            return memo[i][prevIndex + 1];
        }
        
        int take = 0;
        // Check validity conditionally before executing `take` branch
        if (prevIndex == -1 || nums[i] > nums[prevIndex]) {
            take = 1 + solve(nums, i + 1, i, memo);
        }
        
        // Always possible to actively skip sequence characters
        int skip = solve(nums, i + 1, prevIndex, memo);
        
        return memo[i][prevIndex + 1] = Math.max(take, skip);
    }
}
