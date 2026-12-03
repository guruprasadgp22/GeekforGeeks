/*
Problem: M Coloring Problem 1587115620
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/m-coloring-problem-1587115620/1
*/

class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int n = adj.size();
        int[] visited = new int[n];
        Arrays.fill(visited, -1);
        return solve(adj, n, m, 0, visited);
    }
    
    private boolean solve(ArrayList<ArrayList<Integer>> adj, int n, int m, int i, int[] visited) {
        if(i == n) {
            return true;
        }
        
        for(int j = 0;j<m;j++) {
            if(isSafe(i, adj, j, visited)) {
                visited[i] = j;
                if(solve(adj, n, m, i+1, visited)) {
                    return true;
                }
                visited[i] = -1;
            }
        }
        
        return false;
    }
    
    private boolean isSafe(int node, ArrayList<ArrayList<Integer>> adj, int color, int[] visited) {
        for(int x: adj.get(node)) {
            if(color == visited[x]) {
                return false;
            }