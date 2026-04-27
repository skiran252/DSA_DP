package dp;

import java.util.Arrays;

/**
 * Problem: Maximum Sum Increasing Subsequence
 * Link: https://www.geeksforgeeks.org/problems/maximum-sum-increasing-subsequence4749/1
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N)
 */
public class MaxSumIncreasingSubsequence {

    public int maxSumIS(int[] arr, int n) {
        int[] memo = new int[n];
        Arrays.fill(memo, -1);

        int maxSum = 0;
        for (int i = 0; i < n; i++) {
            maxSum = Math.max(maxSum, solve(arr, i, memo));
        }
        return maxSum;
    }

    // Returns max sum of an increasing subsequence ending at index i
    private int solve(int[] arr, int i, int[] memo) {
        if (memo[i] != -1) return memo[i];

        // At minimum, the subsequence contains just arr[i]
        int maxSum = arr[i];
        for (int j = 0; j < i; j++) {
            if (arr[j] < arr[i]) {
                maxSum = Math.max(maxSum, solve(arr, j, memo) + arr[i]);
            }
        }

        return memo[i] = maxSum;
    }
}
