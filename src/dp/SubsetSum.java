package dp;

/**
 * Problem: Subset Sum
 * Link: https://www.geeksforgeeks.org/problems/subset-sum-problem-1611555638/1
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N * sum)
 * Space Complexity: O(N * sum)
 */
public class SubsetSum {

    public boolean isSubsetSum(int arr[], int sum) {
        int n = arr.length;
        Boolean[][] memo = new Boolean[n][sum + 1];
        return solve(arr, n - 1, sum, memo);
    }

    private boolean solve(int[] arr, int i, int sum, Boolean[][] memo) {
        if (sum == 0)
            return true; // Reached specific target optimally
        if (i < 0 || sum < 0)
            return false; // Array exhausted or target overshot

        if (memo[i][sum] != null) {
            return memo[i][sum];
        }

        boolean take = false;
        // Choice 1: Subtract array weight assuming value
        if (arr[i] <= sum) {
            take = solve(arr, i - 1, sum - arr[i], memo);
        }

        // Choice 2: Discard element assuming sequence
        boolean skip = solve(arr, i - 1, sum, memo);

        boolean res = take || skip;
        return memo[i][sum] = res;
    }
}
