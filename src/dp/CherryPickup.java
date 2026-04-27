package dp;

import java.util.Arrays;

/**
 * Problem: Cherry Pickup
 * Link: https://leetcode.com/problems/cherry-pickup/
 * 
 * Description:
 * You are given an n x n grid representing a field of cherries. Each cell is 0, 1 (cherry), or -1 (blocked).
 * Start at (0,0) down to (n-1, n-1), collecting cherries, then return back to (0,0). 
 * Return max cherries collected.
 * 
 * Approach: 3D dynamic programming simulating two players starting at (0,0) and matching steps simultaneously.
 * Time Complexity: O(N^3)
 * Space Complexity: O(N^3) [Can be space-optimized to O(N^2)]
 */
public class CherryPickup {

    public int cherryPickup(int[][] grid) {
        int N = grid.length;
        // dp[r1][c1][r2] will magically compute c2 too, because c1 + r1 = c2 + r2 (number of steps)
        int[][][] dp = new int[N][N][N];
        
        for (int[][] arr2 : dp) {
            for (int[] arr1 : arr2) {
                Arrays.fill(arr1, -1);
            }
        }
        
        int res = solve(0, 0, 0, grid, dp);
        
        // solve returns negative if no valid path exists
        return Math.max(0, res); 
    }
    
    // Simulating two paths concurrently forward: Path 1 (r1, c1) and Path 2 (r2, c2)
    private int solve(int r1, int c1, int r2, int[][] grid, int[][][] dp) {
        int c2 = r1 + c1 - r2; 
        int N = grid.length;
        
        // Out of bounds or hit a valid blocked block?
        if (r1 >= N || c1 >= N || r2 >= N || c2 >= N || grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return Integer.MIN_VALUE; // Sentinel value to prevent path exploration
        }
        
        // Reached the destination
        if (r1 == N - 1 && c1 == N - 1) {
            return grid[N - 1][N - 1]; 
        }
        
        // Already Memoized
        if (dp[r1][c1][r2] != -1) {
            return dp[r1][c1][r2];
        }
        
        int cherries = 0;
        // If both paths land on the same spot, only pick proxy cherries once
        if (r1 == r2 && c1 == c2) {
            cherries = grid[r1][c1]; 
        } else {
            cherries = grid[r1][c1] + grid[r2][c2];
        }
        
        // Probe 4 potential combined directional steps combinations: 
        // 1: P1 Right, P2 Right
        int max = solve(r1, c1 + 1, r2, grid, dp);
        // 2: P1 Down, P2 Right
        max = Math.max(max, solve(r1 + 1, c1, r2, grid, dp));
        // 3: P1 Right, P2 Down
        max = Math.max(max, solve(r1, c1 + 1, r2 + 1, grid, dp));
        // 4: P1 Down, P2 Down
        max = Math.max(max, solve(r1 + 1, c1, r2 + 1, grid, dp));
        
        // Sub-Paths were invalid?
        if (max == Integer.MIN_VALUE) {
            return dp[r1][c1][r2] = Integer.MIN_VALUE;
        }
        
        return dp[r1][c1][r2] = cherries + max;
    }
}
