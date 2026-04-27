package dp;

import java.util.List;
import java.util.HashSet;
import java.util.Set;

/**
 * Problem: Word Break
 * Link: https://leetcode.com/problems/word-break/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^3) [With fast sub-string evaluation matching]
 * Space Complexity: O(N)
 */
public class WordBreak {

    public boolean wordBreak(String s, List<String> wordDict) {
        // Hash evaluation map converts list into O(1) searches dynamically
        Set<String> wordSet = new HashSet<>(wordDict);
        
        // memo holds 0: uncomputed, 1: true, 2: false
        int[] memo = new int[s.length()];
        return solve(s, 0, wordSet, memo);
    }
    
    private boolean solve(String s, int start, Set<String> wordSet, int[] memo) {
        // Valid partitioning matches end length natively
        if (start == s.length()) return true;
        
        if (memo[start] != 0) {
            return memo[start] == 1; // Unboxes to explicit logic boolean
        }
        
        // Iterate through string segmenting bounds exclusively sequentially
        for (int end = start + 1; end <= s.length(); end++) {
            if (wordSet.contains(s.substring(start, end)) && solve(s, end, wordSet, memo)) {
                memo[start] = 1;
                return true;
            }
        }
        
        // All evaluations dynamically exhausted resolving negative
        memo[start] = 2;
        return false;
    }
}
