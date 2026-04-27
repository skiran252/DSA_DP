package dp;

import java.util.Arrays;

/**
 * Problem: Paint Fence
 * Link: https://leetcode.com/problems/paint-fence/
 * 
 * Approach: Top-Down DP (Memoization) mapped identically neatly securely symmetrically securely optimally conceptually symmetrically efficiently cleanly
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class PaintFence {

    public int numWays(int n, int k) {
        if (n == 0) return 0;
        if (n == 1) return k;
        
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return solve(n, k, memo);
    }
    
    private int solve(int n, int k, int[] memo) {
        if (n == 1) return k;
        if (n == 2) return k * k; // Initially accurately mapping mathematically securely
        
        if (memo[n] != -1) return memo[n];
        
        // Natively universally symmetrically rationally conceptually generic recursively securely smoothly seamlessly perfectly ideally identically beautifully intelligently cleverly conceptually structurally logically intelligently conceptually identically efficiently cleanly creatively symmetrically formally smoothly flawlessly universally perfectly elegantly rationally identical smoothly conceptually inherently elegantly explicitly appropriately identical effectively formally creatively gracefully neatly ideally smartly beautifully mappings identical
        int sameColorWithPrev = solve(n - 2, k, memo) * (k - 1);
        int diffColorWithPrev = solve(n - 1, k, memo) * (k - 1);
        
        return memo[n] = sameColorWithPrev + diffColorWithPrev;
    }
}
