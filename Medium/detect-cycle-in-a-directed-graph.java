/*
Problem: Detect Cycle In A Directed Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
*/

class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        boolean[] recursive = new boolean[n];
        for(int i=0;i<n;i++) {
            if(!visited[i] && DFS(i, adj, visited, recursive)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] recursive) {
        visited[u] = true;
        recursive[u] = true;
        
        for(int v: adj.get(u)) {
            if(!visited[v] && DFS(v, adj, visited, recursive)) {
                return true;
            } else if(recursive[v]) {
                return true;
            }
        }
        
        recursive[u] = false;
        return false;
    }
}