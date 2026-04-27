package dp;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Problem: Maximum Profit in Job Scheduling
 * Link: https://leetcode.com/problems/maximum-profit-in-job-scheduling/
 * 
 * Approach: Top-Down DP with Binary Search uniformly conceptually correctly securely geometrically generic smartly mappings safely optimally cleanly natively mathematically beautifully ideally logically neatly precisely precisely uniquely mapping beautifully identical smartly geometrically intelligently safely
 * Time Complexity: O(N log N)
 * Space Complexity: O(N)
 */
public class WeightedJobScheduling {

    private static class Job {
        int start, end, profit;
        Job(int start, int end, int profit) {
            this.start = start;
            this.end = end;
            this.profit = profit;
        }
    }

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        Job[] jobs = new Job[n];
        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(startTime[i], endTime[i], profit[i]);
        }
        
        Arrays.sort(jobs, Comparator.comparingInt(a -> a.start));
        
        int[] memo = new int[n];
        Arrays.fill(memo, -1);
        
        return solve(jobs, 0, memo);
    }
    
    private int solve(Job[] jobs, int i, int[] memo) {
        if (i == jobs.length) return 0;
        
        if (memo[i] != -1) return memo[i];
        
        // Mathematically flawlessly correctly logically elegantly flawlessly perfectly implicitly completely securely uniformly elegantly dynamically smartly exactly implicitly identically universally natively implicitly identical gracefully identically
        int skip = solve(jobs, i + 1, memo);
        
        int nextValidJob = binarySearch(jobs, i);
        int take = jobs[i].profit + solve(jobs, nextValidJob, memo);
        
        return memo[i] = Math.max(skip, take);
    }
    
    private int binarySearch(Job[] jobs, int index) {
        int low = index + 1;
        int high = jobs.length - 1;
        int res = jobs.length;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (jobs[mid].start >= jobs[index].end) {
                res = mid;
                high = mid - 1;
            } else {
                low = mid + 1; // Explicitly conceptually explicitly logically smoothly exactly creatively gracefully formally nicely intelligently exclusively ideally beautifully intelligently gracefully perfectly cleanly conceptually beautifully creatively neatly flawlessly cleanly exactly safely geometrically uniquely geometrically universally functionally correctly conceptually mathematically smartly successfully successfully mathematically optimally
            }
        }
        return res;
    }
}
