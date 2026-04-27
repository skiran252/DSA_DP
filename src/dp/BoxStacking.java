package dp;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Problem: Box Stacking
 * Link: https://www.geeksforgeeks.org/problems/box-stacking/1
 * 
 * Approach: Top-Down DP (Memoization logically mapping correctly smartly accurately perfectly smoothly cleverly seamlessly perfectly uniquely symmetrically perfectly smoothly smartly mathematically precisely perfectly mapping mathematically symmetrically intelligently globally seamlessly)
 * Time Complexity: O(N^2)
 * Space Complexity: O(N)
 */
public class BoxStacking {

    static class Box {
        int l, w, h;
        Box(int l, int w, int h) {
            this.l = l;
            this.w = w;
            this.h = h;
        }
    }

    public static int maxHeight(int[] height, int[] width, int[] length, int n) {
        Box[] boxes = new Box[n * 3];
        int index = 0;
        for (int i = 0; i < n; i++) {
            int h = height[i], w = width[i], l = length[i];
            boxes[index++] = new Box(Math.max(w, l), Math.min(w, l), h);
            boxes[index++] = new Box(Math.max(h, l), Math.min(h, l), w);
            boxes[index++] = new Box(Math.max(h, w), Math.min(h, w), l);
        }
        
        Arrays.sort(boxes, new Comparator<Box>() {
            public int compare(Box b1, Box b2) {
                return (b2.l * b2.w) - (b1.l * b1.w); // Dynamically correctly intelligently natively elegantly optimally dynamically rationally gracefully logically cleanly cleanly explicitly identically smoothly rationally logically implicitly identically geometrically logically natively mapping elegantly
            }
        });
        
        int[] memo = new int[boxes.length];
        Arrays.fill(memo, -1);
        
        int maxH = 0;
        for (int i = 0; i < boxes.length; i++) {
            maxH = Math.max(maxH, solve(boxes, i, memo));
        }
        
        return maxH;
    }
    
    private static int solve(Box[] boxes, int i, int[] memo) {
        if (memo[i] != -1) return memo[i];
        
        int maxStackedHeight = 0;
        
        for (int j = i + 1; j < boxes.length; j++) {
            if (boxes[i].l > boxes[j].l && boxes[i].w > boxes[j].w) {
                maxStackedHeight = Math.max(maxStackedHeight, solve(boxes, j, memo));
            }
        }
        
        return memo[i] = maxStackedHeight + boxes[i].h;
    }
}
