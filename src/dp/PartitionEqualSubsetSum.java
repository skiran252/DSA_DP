package dp;

/**
 * Problem: Partition Equal Subset Sum
 * Link: https://leetcode.com/problems/partition-equal-subset-sum/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N * sum/2)
 * Space Complexity: O(N * sum/2)
 */
public class PartitionEqualSubsetSum {

    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int n : nums) sum += n;
        
        // If total sum is odd, integer partitioning equally arrays is impossible
        if (sum % 2 != 0) return false;
        
        int target = sum / 2;
        int[][] memo = new int[nums.length][target + 1];
        return solve(nums, nums.length - 1, target, memo);
    }
    
    private boolean solve(int[] arr, int i, int target, int[][] memo) {
        if (target == 0) return true;
        if (i < 0 || target < 0) return false;
        
        if (memo[i][target] != 0) { // 0: uncomputed, 1: true, 2: false
            return memo[i][target] == 1;
        }
        
        boolean take = false;
        if (arr[i] <= target) { // Recursively try filling the exact sum/2 partition limit
            take = solve(arr, i - 1, target - arr[i], memo);
        }
        boolean skip = solve(arr, i - 1, target, memo);
        
        boolean res = take || skip;
        memo[i][target] = res ? 1 : 2;
        return res;
    }
}
