/*
Problem: Path Exists
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/path-exists/1
*/

class Solution {
    public boolean checkPath(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        DFS(u, adj, visited);
        return visited[u] && visited[v];
    }
    
    private void DFS(int source, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[source] = true;
        for(int x: adj.get(source)) {
            if(!visited[x]) {
                DFS(x, adj, visited);
            }
        }
    }
}