package dp;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Hamiltonian Path
 * Link: https://www.geeksforgeeks.org/problems/hamiltonian-path2522/1
 * 
 * Approach: Top-Down DP recursively tracking visited node sets cleanly
 * Time Complexity: O(N!) (Without bitmask DP) / O(N^2 * 2^N) (With bitmask)
 * Space Complexity: O(N)
 */
public class HamiltonianPath {
    
    boolean check(int N, int M, ArrayList<ArrayList<Integer>> Edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());
        for (ArrayList<Integer> edge : Edges) {
            adj.get(edge.get(0)).add(edge.get(1));
            adj.get(edge.get(1)).add(edge.get(0));
        }
        
        boolean[] visited = new boolean[N + 1];
        for (int i = 1; i <= N; i++) {
            if (solve(i, 1, N, adj, visited)) return true;
        }
        return false;
    }
    
    private boolean solve(int node, int count, int N, List<List<Integer>> adj, boolean[] visited) {
        if (count == N) return true;
        
        visited[node] = true;
        
        for (int next : adj.get(node)) {
            if (!visited[next]) {
                if (solve(next, count + 1, N, adj, visited)) return true;
            }
        }
        
        visited[node] = false;
        return false;
    }
}
