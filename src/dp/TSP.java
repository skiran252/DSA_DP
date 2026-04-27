package dp;

import java.util.Arrays;

/**
 * Problem: Travelling Salesman Problem (TSP)
 * Link: https://www.geeksforgeeks.org/problems/travelling-salesman-problem2732/1
 * 
 * Description:
 * Given a 2D grid of city costs, find the shortest route traversing all cities 
 * and returning to origin (City 0).
 * 
 * Approach: DP with Bitmasking (Top-Down Memoization)
 * Time Complexity: O(N^2 * 2^N)
 * Space Complexity: O(N * 2^N)
 */
public class TSP {

    public int travellingSalesmanProblem(int[][] cost) {
        int n = cost.length;
        
        // Bitmask denoting all N cities have been visited
        int VISITED_ALL = (1 << n) - 1; 
        
        // dp[mask][current_city]
        int[][] dp = new int[1 << n][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        
        // Starting from City 0
        return tspRecur(1, 0, cost, dp, VISITED_ALL, n);
    }
    
    // Evaluates optimal completion spanning sequence towards return path
    private int tspRecur(int mask, int pos, int[][] cost, int[][] dp, int VISITED_ALL, int n) {
        if (mask == VISITED_ALL) {
            // Once all states are visited, mandatory to return to starting node (0)
            return cost[pos][0]; 
        }
        
        if (dp[mask][pos] != -1) {
            return dp[mask][pos];
        }
        
        int minCost = Integer.MAX_VALUE;
        
        // Try traversing to unvisited cities
        for (int city = 0; city < n; city++) {
            // Check if city is unvisited AND there is a viable path
            if ((mask & (1 << city)) == 0 && cost[pos][city] != 0) {
                // Compute state cost from traversing and recurring
                int newAns = cost[pos][city] + tspRecur(mask | (1 << city), city, cost, dp, VISITED_ALL, n);
                minCost = Math.min(minCost, newAns);
            }
        }
        
        return dp[mask][pos] = minCost;
    }
}
