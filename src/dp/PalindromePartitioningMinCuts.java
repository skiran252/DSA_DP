package dp;

import java.util.Arrays;

/**
 * Problem: Palindrome Partitioning II
 * Link: https://leetcode.com/problems/palindrome-partitioning-ii/
 * 
 * Approach: Bottom-Up DP with Expand Around Center
 * Time Complexity: O(N^2)
 * Space Complexity: O(N)
 */
public class PalindromePartitioningMinCuts {

    public int minCut(String s) {
        int n = s.length();
        
        // cuts[i] will store the minimum cuts needed for substring s[0...i]
        int[] cuts = new int[n];
        for (int i = 0; i < n; i++) {
            cuts[i] = i; // Max cuts is just cutting every single character
        }

        // Use the "Expand Around Center" approach to populate the DP array
        for (int mid = 0; mid < n; mid++) {
            
            // 1. Expand around center for odd-length palindromes (center is `mid`)
            for (int start = mid, end = mid; start >= 0 && end < n && s.charAt(start) == s.charAt(end); start--, end++) {
                int newCut = (start == 0) ? 0 : cuts[start - 1] + 1;
                cuts[end] = Math.min(cuts[end], newCut);
            }
            
            // 2. Expand around center for even-length palindromes (center is between `mid-1` and `mid`)
            for (int start = mid - 1, end = mid; start >= 0 && end < n && s.charAt(start) == s.charAt(end); start--, end++) {
                int newCut = (start == 0) ? 0 : cuts[start - 1] + 1;
                cuts[end] = Math.min(cuts[end], newCut);
            }
        }
        
        return cuts[n - 1];
    }
}
