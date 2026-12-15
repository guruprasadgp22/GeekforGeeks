/*
Problem: Detect Cycle In An Undirected Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1
*/

class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                if(DFS(i, -1, adj, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean DFS(int u, int parentU, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[u] = true;
        
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                if(DFS(v, u, adj, visited)) {
                    return true;
                }
            } else if(parentU  != v) {
                return true;
            }
        }
        
        return false;
    }
}