package dp;

import java.util.Arrays;

/**
 * Problem: Count Subsets with XOR Equal to Target
 * Link: https://www.geeksforgeeks.org/problems/subsets-with-xor-value2023/1
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N * maxXOR)
 * Space Complexity: O(N * maxXOR)
 */
public class SubsetXORCount {

    public int countSubsets(int[] nums, int target) {
        // XOR result is bounded by OR of all elements
        int maxXor = 0;
        for (int num : nums) maxXor |= num;

        // Target unreachable if it has bits outside the possible range
        if (target > maxXor) return 0;

        int[][] memo = new int[nums.length][maxXor + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(nums, 0, 0, target, memo);
    }

    // solve(idx, currentXor) = count of subsets from idx..n-1 that complete to target
    private int solve(int[] nums, int idx, int currentXor, int target, int[][] memo) {
        if (idx == nums.length) {
            return currentXor == target ? 1 : 0;
        }
        if (memo[idx][currentXor] != -1) return memo[idx][currentXor];

        // Include current element in the subset
        int include = solve(nums, idx + 1, currentXor ^ nums[idx], target, memo);
        // Exclude current element from the subset
        int exclude = solve(nums, idx + 1, currentXor, target, memo);

        return memo[idx][currentXor] = include + exclude;
    }
}
