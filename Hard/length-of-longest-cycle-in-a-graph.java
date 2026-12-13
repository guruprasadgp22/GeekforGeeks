/*
Problem: Length Of Longest Cycle In A Graph
Difficulty: Hard
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1
*/

class Solution {
    int res;
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        res = -1;
        int n = adj.size();
        boolean[] visited = new boolean[n];
        boolean[] recursion = new boolean[n];
        int[] count = new int[n];
        Arrays.fill(count, 1);
        
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                DFS(i, adj, visited, recursion, count);
            }
        }
        return res;
    }
    
    private void DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] recursion, int[] count) {
        visited[u] = true;
        recursion[u] = true;
        
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                count[v] = count[u]+1;
                DFS(v, adj, visited, recursion, count);
            } else if(recursion[v]) {
                res = Math.max(res, count[u] - count[v] + 1);
            }
        }