package dp;

/**
 * Problem: Stone Game II
 * Link: https://leetcode.com/problems/stone-game-ii/
 * 
 * Description:
 * Alice and Bob take turns, Alice starting. Initially M=1.
 * On each turn, the player takes between 1 and 2M consecutive piles.
 * Then M is updated to max(M, X), where X is the number of piles picked.
 * Find the maximum total number of stones Alice can get.
 * 
 * Approach: DP with Memoization (Minimax Pattern)
 * Time Complexity: O(N^3)
 * Space Complexity: O(N^2)
 */
public class StoneGameII {

    public int stoneGameII(int[] piles) {
        int n = piles.length;
        // memo[i][M]
        int[][] dp = new int[n][n + 1];
        
        // Suffix sums array to easily calculate how many stones are remaining in piles[i..n-1]
        int[] suffixSum = new int[n];
        suffixSum[n - 1] = piles[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixSum[i] = suffixSum[i + 1] + piles[i];
        }
        
        return solve(0, 1, piles, dp, suffixSum);
    }
    
    // Returns max stones the current player can get starting at index i with M
    private int solve(int i, int m, int[] piles, int[][] dp, int[] suffixSum) {
        if (i >= piles.length) return 0;
        
        // If the player can simply take all remaining piles, do so! Max M is bounded.
        if (i + 2 * m >= piles.length) {
            return suffixSum[i]; 
        }
        
        if (dp[i][m] != 0) return dp[i][m];
        
        // Calculate the MINIMUM stones the opponent can get
        int minOpponentPoints = Integer.MAX_VALUE;
        for (int x = 1; x <= 2 * m; x++) {
            // Evaluates outcome for opponent if I pick 'x' piles
            int opponentOutcome = solve(i + x, Math.max(m, x), piles, dp, suffixSum);
            minOpponentPoints = Math.min(minOpponentPoints, opponentOutcome);
        }
        
        // My max score = Total stones remaining - opponent's optimal max score from what remains
        dp[i][m] = suffixSum[i] - minOpponentPoints;
        return dp[i][m];
    }
}
