package dp;

import java.util.Arrays;

/**
 * Problem: Optimal Binary Search Tree
 * Link: https://www.geeksforgeeks.org/problems/optimal-binary-search-tree2214/1
 * 
 * Description:
 * Given a sorted array keys[0.. n-1] of search keys and an array freq[0.. n-1] 
 * of frequency counts, where freq[i] is the number of searches to keys[i].
 * Construct a binary search tree of all keys such that the total cost of all 
 * the searches is as small as possible.
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^3)
 * Space Complexity: O(N^2)
 */
public class OptimalBST {

    public int optimalSearchTree(int[] keys, int[] freq, int n) {
        // memo[i][j] stores the optimal cost to form a BST from array subset index i to j
        int[][] memo = new int[n][n];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        
        return solve(freq, 0, n - 1, memo);
    }
    
    private int solve(int[] freq, int i, int j, int[][] memo) {
        // Base cases
        if (i > j) return 0; // null tree
        if (i == j) return freq[i]; // single node tree cost is its frequency
        
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        
        // Sum of frequencies in the current tree range
        int sum = sumFreq(freq, i, j);
        
        int minCost = Integer.MAX_VALUE;
        
        // Try every node in current range as the root of the tree
        for (int r = i; r <= j; r++) {
            int leftCost = solve(freq, i, r - 1, memo);
            int rightCost = solve(freq, r + 1, j, memo);
            
            // The cost of current tree is:
            // cost of left subtree + cost of right subtree + sum of all node frequencies in current tree
            int currentCost = leftCost + rightCost + sum;
            
            minCost = Math.min(minCost, currentCost);
        }
        
        return memo[i][j] = minCost;
    }
    
    // Helper function to calculate sum of frequencies
    private int sumFreq(int[] freq, int i, int j) {
        int sum = 0;
        for (int k = i; k <= j; k++) {
            sum += freq[k];
        }
        return sum;
    }
}
