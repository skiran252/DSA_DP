package dp;

import java.util.Arrays;

/**
 * Problem: Russian Doll Envelopes
 * Link: https://leetcode.com/problems/russian-doll-envelopes/
 * 
 * Approach: Sort + Top-Down DP (LIS on heights)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N)
 * 
 * Note: O(N log N) possible via patience sorting on heights after sort.
 */
public class RussianDollEnvelopes {

    public int maxEnvelopes(int[][] envelopes) {
        // Width ascending; height descending for same width prevents
        // two envelopes with same width from being in the same chain
        Arrays.sort(envelopes, (a, b) -> a[0] != b[0] ? a[0] - b[0] : b[1] - a[1]);

        int n = envelopes.length;
        int[] memo = new int[n];
        Arrays.fill(memo, -1);

        int maxLen = 0;
        for (int i = 0; i < n; i++) {
            maxLen = Math.max(maxLen, solve(envelopes, i, memo));
        }
        return maxLen;
    }

    // LIS on heights: solve(i) = longest nesting chain ending at envelope i
    private int solve(int[][] env, int i, int[] memo) {
        if (memo[i] != -1) return memo[i];

        int maxLen = 1;
        for (int j = 0; j < i; j++) {
            // After sorting, only need to check height strictly increasing
            if (env[j][1] < env[i][1]) {
                maxLen = Math.max(maxLen, 1 + solve(env, j, memo));
            }
        }

        return memo[i] = maxLen;
    }
}
