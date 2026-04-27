package dp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Problem: Word Break II
 * Link: https://leetcode.com/problems/word-break-ii/
 * 
 * Approach: Top-Down DP (Memoization)
 * Time Complexity: O(N^2 * 2^N) worst case, typically much better with pruning
 * Space Complexity: O(N * 2^N) for storing all valid sentences
 */
public class WordBreakII {

    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();
        return solve(s, 0, wordSet, memo);
    }

    private List<String> solve(String s, int start, Set<String> wordSet, Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) return memo.get(start);

        List<String> result = new ArrayList<>();
        // Successfully segmented the entire string
        if (start == s.length()) {
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (wordSet.contains(word)) {
                // Recursively collect all valid suffixes
                List<String> suffixes = solve(s, end, wordSet, memo);
                for (String suffix : suffixes) {
                    result.add(word + (suffix.isEmpty() ? "" : " " + suffix));
                }
            }
        }

        memo.put(start, result);
        return result;
    }
}
