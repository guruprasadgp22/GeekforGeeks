/*
Problem: Depth First Traversal For A Graph
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/depth-first-traversal-for-a-graph/1
*/

class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        boolean[] visited = new boolean[n];
        DFS(0, adj, res, visited);
        return res;
    }
    
    private void DFS(int u, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> res, boolean[] visited) {
        visited[u] = true;
        res.add(u);
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                DFS(v, adj, res, visited);
            }
        }
    }
}