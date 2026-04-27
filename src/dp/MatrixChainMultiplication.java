package dp;

import java.util.Arrays;

/**
 * Problem: Matrix Chain Multiplication
 * Link: https://www.geeksforgeeks.org/problems/matrix-chain-multiplication0303/1
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^3)
 * Space Complexity: O(N^2)
 */
public class MatrixChainMultiplication {

    static int matrixMultiplication(int N, int arr[]) {
        int[][] memo = new int[N][N];
        for (int[] row : memo) Arrays.fill(row, -1);
        // Interval spanning natively handles 1..N-1 structurally mappings implicitly mathematically evaluating sequences dynamically
        return solve(arr, 1, N - 1, memo);
    }
    
    private static int solve(int[] arr, int i, int j, int[][] memo) {
        if (i == j) return 0; // Singular matrix intrinsically resolved mapping logic naturally avoiding limits uniformly
        
        if (memo[i][j] != -1) return memo[i][j];
        
        int minCost = Integer.MAX_VALUE;
        
        for (int k = i; k < j; k++) {
            // Explanation for: arr[i-1] * arr[k] * arr[j]
            // 1. The left subproblem (from index i to k) results in a matrix of dimensions: arr[i-1] x arr[k]
            // 2. The right subproblem (from index k+1 to j) results in a matrix of dimensions: arr[k] x arr[j]
            // 3. The cost to multiply an (A x B) matrix by a (B x C) matrix is A * B * C.
            //    Here, A = arr[i-1], B = arr[k], C = arr[j].
            //
            // Example:
            // Given arr = [10, 20, 30, 40] -> Matrices: A (10x20), B (20x30), C (30x40)
            // If i=1 (matrix A), j=3 (matrix C), and we partition at k=1 (i.e., A * (B*C)):
            // - Left matrix A dimensions: 10x20 -> (arr[0] x arr[1])
            // - Right matrix (B*C) dimensions: 20x40 -> (arr[1] x arr[3])
            // - Cost to multiply A and (B*C): 10 * 20 * 40 -> (arr[i-1] * arr[k] * arr[j])
            int cost = solve(arr, i, k, memo) + 
                       solve(arr, k + 1, j, memo) + 
                       (arr[i - 1] * arr[k] * arr[j]);
                       
            minCost = Math.min(minCost, cost);
        }
        
        return memo[i][j] = minCost;
    }

    public static void main(String[] args) {
        // Example from the explanation:
        // arr = [10, 20, 30, 40]
        // Matrices: A (10x20), B (20x30), C (30x40)
        int[] arr = {10, 20, 30, 40};
        int N = arr.length;
        
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Matrix Dimensions:");
        System.out.println("A: " + arr[0] + " x " + arr[1]);
        System.out.println("B: " + arr[1] + " x " + arr[2]);
        System.out.println("C: " + arr[2] + " x " + arr[3]);
        System.out.println();
        
        int minOperations = matrixMultiplication(N, arr);
        
        System.out.println("Minimum number of multiplications is: " + minOperations);
        // The optimal way is (A * B) * C -> (10*20*30) + (10*30*40) = 6000 + 12000 = 18000
    }
}
