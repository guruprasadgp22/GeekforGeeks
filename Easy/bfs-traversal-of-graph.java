/*
Problem: Bfs Traversal Of Graph
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/bfs-traversal-of-graph/1
*/

class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        boolean[] visited = new boolean[n];
        ArrayList<Integer> res = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        visited[0] = true;
        res.add(0);
        
        while(!queue.isEmpty()) {
            int u = queue.poll();
            
            for(int v: adj.get(u)) {
                if(!visited[v]) {
                    visited[v] = true;
                    res.add(v);
                    queue.add(v);
                }
            }
        }
        
        return res;
    }
}