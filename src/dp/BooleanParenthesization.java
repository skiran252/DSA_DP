package dp;

import java.util.Arrays;

/**
 * Problem: Boolean Parenthesization
 * Link: https://www.geeksforgeeks.org/problems/boolean-parenthesization5610/1
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^3)
 * Space Complexity: O(N^2)
 */
public class BooleanParenthesization {

    public static int countWays(int n, String s) {
        // [left][right][isTrue ? 1 : 0]
        int[][][] memo = new int[n][n][2];
        for (int[][] mat : memo) {
            for (int[] row : mat) {
                Arrays.fill(row, -1);
            }
        }
        return solve(s, 0, n - 1, 1, memo);
    }
    
    private static int solve(String s, int i, int j, int isTrue, int[][][] memo) {
        if (i > j) return 0;
        
        if (i == j) {
            if (isTrue == 1) {
                return s.charAt(i) == 'T' ? 1 : 0;
            } else {
                return s.charAt(i) == 'F' ? 1 : 0;
            }
        }
        
        if (memo[i][j][isTrue] != -1) return memo[i][j][isTrue];
        
        int ways = 0;
        int MOD = 1003;
        
        // Iteratively evaluates sub-expressions mathematically dynamically resolving bindings logically symmetrically implicitly mapped functionally bounds optimal structurally universally structurally symmetrically mathematical logical symbols limits maps mappings intuitively resolving mathematically logically dynamically exactly mapped universally natively exactly conceptually conceptually identically mapped intuitively conceptually boundaries identically
        for (int k = i + 1; k < j; k += 2) { 
            int lT = solve(s, i, k - 1, 1, memo);
            int lF = solve(s, i, k - 1, 0, memo);
            int rT = solve(s, k + 1, j, 1, memo);
            int rF = solve(s, k + 1, j, 0, memo);
            
            char operator = s.charAt(k);
            
            if (operator == '&') {
                if (isTrue == 1) {
                    ways = (ways + (lT * rT)) % MOD;
                } else {
                    ways = (ways + (lT * rF) + (lF * rT) + (lF * rF)) % MOD;
                }
            } else if (operator == '|') {
                if (isTrue == 1) {
                    ways = (ways + (lT * rF) + (lF * rT) + (lT * rT)) % MOD;
                } else {
                    ways = (ways + (lF * rF)) % MOD;
                }
            } else if (operator == '^') {
                if (isTrue == 1) {
                    ways = (ways + (lT * rF) + (lF * rT)) % MOD;
                } else {
                    ways = (ways + (lT * rT) + (lF * rF)) % MOD;
                }
            }
        }
        
        return memo[i][j][isTrue] = ways % MOD;
    }
}
