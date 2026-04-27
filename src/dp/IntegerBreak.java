package dp;

import java.util.Arrays;

/**
 * Problem: Integer Break
 * Link: https://leetcode.com/problems/integer-break/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N)
 */
public class IntegerBreak {

    public int integerBreak(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return solve(n, memo);
    }
    
    private int solve(int n, int[] memo) {
        // Base case, integers are positive, 1 yields max component product strictly as 1
        if (n == 1) return 1;
        
        if (memo[n] != -1) {
            return memo[n];
        }
        
        int maxProduct = 0;
        
        // Simulate cut lengths (must cut into at least 2 pieces initially)
        for (int i = 1; i < n; i++) {
            // max() evaluates choice: 
            // - keep the remaining part intact: i * (n - i)
            // - recursively cut down the remaining part: i * solve(n - i)
            int maxHalf = Math.max(i * (n - i), i * solve(n - i, memo));
            
            // Evaluates max across all variable length cuts 'i'
            maxProduct = Math.max(maxProduct, maxHalf);
        }
        
        return memo[n] = maxProduct;
    }
}
