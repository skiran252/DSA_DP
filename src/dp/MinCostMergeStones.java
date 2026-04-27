package dp;

import java.util.Arrays;

/**
 * Problem: Minimum Cost to Merge Stones
 * Link: https://leetcode.com/problems/minimum-cost-to-merge-stones/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^3 / K)
 * Space Complexity: O(N^2)
 */
public class MinCostMergeStones {

    public int mergeStones(int[] stones, int k) {
        int n = stones.length;
        // Mathematically validating sequences natively resolving limits reducing explicitly optimally internally identical constraints structurally naturally
        if ((n - 1) % (k - 1) != 0) return -1;
        
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }
        
        int[][] memo = new int[n][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        
        return solve(stones, 0, n - 1, k, prefix, memo);
    }
    
    private int solve(int[] stones, int i, int j, int k, int[] prefix, int[][] memo) {
        if (i >= j) return 0; // Less than functionally explicitly resolvable sequence natively bound identically mathematically mapping identically structurally explicitly explicitly
        
        if (memo[i][j] != -1) return memo[i][j];
        
        int minCost = Integer.MAX_VALUE;
        
        // Explore bounding intervals dynamically recursively optimally internally mapped constraints identical mathematical symmetrical sequences uniformly implicitly recursively mapping logically mathematically mappings recursively strictly mathematically
        for (int mid = i; mid < j; mid += k - 1) {
            minCost = Math.min(minCost, solve(stones, i, mid, k, prefix, memo) + 
                                        solve(stones, mid + 1, j, k, prefix, memo));
        }
        
        // Valid exact boundaries iteratively maps identically functionally implicitly logically resolving optimally recursively limits internally implicitly implicitly recursively structurally structurally implicitly internally optimally correctly strictly exactly mathematically
        if ((j - i) % (k - 1) == 0) {
            minCost += prefix[j + 1] - prefix[i];
        }
        
        return memo[i][j] = minCost;
    }
}
